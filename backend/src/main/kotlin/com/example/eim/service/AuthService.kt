package com.example.eim.service

import com.example.eim.model.public.OtpPurpose
import com.example.eim.model.public.User
import com.example.eim.model.public.UserTenant
import com.example.eim.repo.UserRepository
import com.example.eim.repo.UserTenantRepository
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import org.springframework.http.HttpStatus
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.oauth2.jose.jws.MacAlgorithm
import org.springframework.security.oauth2.jwt.JwsHeader
import org.springframework.security.oauth2.jwt.JwtClaimsSet
import org.springframework.security.oauth2.jwt.JwtEncoder
import org.springframework.security.oauth2.jwt.JwtEncoderParameters
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException
import java.time.Instant
import java.time.temporal.ChronoUnit

data class RegisterRequest(
	@field:NotBlank val name: String,
	@field:NotBlank @field:Email val email: String,
	@field:NotBlank val password: String,
	val tenantName: String? = null,
)

data class LoginRequest(
	@field:NotBlank @field:Email val email: String,
	@field:NotBlank val password: String,
)

data class LoginResponse(
	val accessToken: String? = null,
	val tokenType: String = "Bearer",
	val requiresTwoFactor: Boolean = false,
	val userId: Long? = null,
	val name: String? = null,
	val email: String? = null,
	val tenantId: Long? = null,
)

data class OtpRequest(
	@field:NotBlank @field:Email val email: String,
)

data class ResetPasswordRequest(
	@field:NotBlank @field:Email val email: String,
	@field:NotBlank val otp: String,
	@field:NotBlank val newPassword: String,
)

data class TwoFactorLoginRequest(
	@field:NotBlank @field:Email val email: String,
	@field:NotBlank val otp: String,
)

data class AuthResponse(
	val accessToken: String,
	val tokenType: String = "Bearer",
	val userId: Long,
	val name: String,
	val email: String,
	val tenantId: Long?,
)

@Service
class AuthService(
	private val users: UserRepository,
	private val userTenants: UserTenantRepository,
	private val tenantService: TenantService,
	private val jwtEncoder: JwtEncoder,
	private val passwordEncoder: PasswordEncoder,
	private val emailService: EmailService,
	private val otpService: OtpService,
	@org.springframework.beans.factory.annotation.Value("\${app.jwt.access-token-minutes:60}")
	private val accessTokenMinutes: Long,
) {

	@Transactional
	fun register(request: RegisterRequest): AuthResponse {
		if (users.findByEmail(request.email) != null) {
			throw ResponseStatusException(HttpStatus.CONFLICT, "Email already registered")
		}
		val user = users.save(User().apply {
			name = request.name
			email = request.email
			passwordHash = passwordEncoder.encode(request.password) ?: ""
		})
		request.tenantName?.let { tenantName ->
			val tenant = tenantService.create(tenantName, null)
			userTenants.save(UserTenant().apply {
				userId = user.id!!
				tenantRefId = tenant.id!!
				isDefault = true
			})
			user.activeTenantId = tenant.id
			users.save(user)
		}
		emailService.sendWelcome(user.email, user.name)
		return issueToken(user)
	}

	fun login(request: LoginRequest): LoginResponse {
		val user = users.findByEmail(request.email)
			?: throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials")
		if (!user.active || !passwordEncoder.matches(request.password, user.passwordHash)) {
			throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials")
		}
		if (user.twoFactorConfirmedAt != null) {
			otpService.issue(user.email, OtpPurpose.TWO_FACTOR_LOGIN)
			return LoginResponse(requiresTwoFactor = true, email = user.email)
		}
		return issueToken(user).toLoginResponse()
	}

	fun loginTwoFactor(request: TwoFactorLoginRequest): AuthResponse {
		val user = users.findByEmail(request.email)
			?: throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials")
		if (user.twoFactorConfirmedAt == null) {
			throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Two-factor is not enabled for this account")
		}
		otpService.verify(user.email, OtpPurpose.TWO_FACTOR_LOGIN, request.otp)
		return issueToken(user)
	}

	@Transactional
	fun forgotPassword(request: OtpRequest) {
		// Always succeed silently to avoid account enumeration
		users.findByEmail(request.email)?.let {
			otpService.issue(it.email, OtpPurpose.FORGOT_PASSWORD)
		}
	}

	@Transactional
	fun resetPassword(request: ResetPasswordRequest) {
		val user = users.findByEmail(request.email)
			?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid or expired code")
		otpService.verify(user.email, OtpPurpose.FORGOT_PASSWORD, request.otp)
		user.passwordHash = passwordEncoder.encode(request.newPassword) ?: ""
		user.twoFactorRecoveryCodes = null
		users.save(user)
		emailService.sendPasswordResetConfirm(user.email)
	}

	@Transactional
	fun twoFactorSetup(userId: Long) {
		val user = users.findById(userId)
			.orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "User not found") }
		otpService.issue(user.email, OtpPurpose.TWO_FACTOR_SETUP)
	}

	@Transactional
	fun twoFactorConfirm(userId: Long, otp: String) {
		val user = users.findById(userId)
			.orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "User not found") }
		otpService.verify(user.email, OtpPurpose.TWO_FACTOR_SETUP, otp)
		user.twoFactorConfirmedAt = Instant.now()
		users.save(user)
	}

	@Transactional
	fun twoFactorDisable(userId: Long) {
		val user = users.findById(userId)
			.orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "User not found") }
		user.twoFactorConfirmedAt = null
		user.twoFactorSecret = null
		user.twoFactorRecoveryCodes = null
		users.save(user)
	}

	@Transactional
	fun switchTenant(userId: Long, tenantId: Long): AuthResponse {
		val user = users.findById(userId)
			.orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "User not found") }
		val membership = userTenants.findByUserIdAndTenantRefId(userId, tenantId)
			?: throw ResponseStatusException(HttpStatus.FORBIDDEN, "User is not a member of this tenant")
		user.activeTenantId = membership.tenantRefId
		return issueToken(users.save(user))
	}

	fun issueToken(user: User): AuthResponse {
		val now = Instant.now()
		val builder = JwtClaimsSet.builder()
			.issuer("eim")
			.issuedAt(now)
			.expiresAt(now.plus(accessTokenMinutes, ChronoUnit.MINUTES))
			.subject(user.id.toString())
			.claim("name", user.name)
			.claim("email", user.email)
		user.activeTenantId?.let { builder.claim("tid", it) }
		val claims = builder.build()
		val token = jwtEncoder.encode(
			JwtEncoderParameters.from(JwsHeader.with(MacAlgorithm.HS256).build(), claims),
		).tokenValue
		return AuthResponse(
			accessToken = token,
			userId = user.id!!,
			name = user.name,
			email = user.email,
			tenantId = user.activeTenantId,
		)
	}

	private fun AuthResponse.toLoginResponse() = LoginResponse(
		accessToken = accessToken,
		tokenType = tokenType,
		userId = userId,
		name = name,
		email = email,
		tenantId = tenantId,
	)
}
