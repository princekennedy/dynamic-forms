package com.example.eim.web

import com.example.eim.config.SecurityUtils
import com.example.eim.service.AuthResponse
import com.example.eim.service.AuthService
import com.example.eim.service.LoginRequest
import com.example.eim.service.LoginResponse
import com.example.eim.service.OtpRequest
import com.example.eim.service.RegisterRequest
import com.example.eim.service.ResetPasswordRequest
import com.example.eim.service.TwoFactorLoginRequest
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/auth")
class AuthController(private val authService: AuthService) {

	@PostMapping("/register")
	@ResponseStatus(HttpStatus.CREATED)
	fun register(@Valid @RequestBody request: RegisterRequest): AuthResponse =
		authService.register(request)

	@PostMapping("/login")
	fun login(@Valid @RequestBody request: LoginRequest): LoginResponse =
		authService.login(request)

	@PostMapping("/login/2fa")
	fun loginTwoFactor(@Valid @RequestBody request: TwoFactorLoginRequest): AuthResponse =
		authService.loginTwoFactor(request)

	@PostMapping("/forgot-password")
	@ResponseStatus(HttpStatus.ACCEPTED)
	fun forgotPassword(@Valid @RequestBody request: OtpRequest) {
		authService.forgotPassword(request)
	}

	@PostMapping("/reset-password")
	fun resetPassword(@Valid @RequestBody request: ResetPasswordRequest): Map<String, String> {
		authService.resetPassword(request)
		return mapOf("message" to "Password updated")
	}

	@PostMapping("/2fa/setup")
	@ResponseStatus(HttpStatus.ACCEPTED)
	fun twoFactorSetup() {
		authService.twoFactorSetup(currentUserId())
	}

	@PostMapping("/2fa/confirm")
	fun twoFactorConfirm(@RequestParam otp: String): Map<String, String> {
		authService.twoFactorConfirm(currentUserId(), otp)
		return mapOf("message" to "Two-factor authentication enabled")
	}

	@PostMapping("/2fa/disable")
	fun twoFactorDisable(): Map<String, String> {
		authService.twoFactorDisable(currentUserId())
		return mapOf("message" to "Two-factor authentication disabled")
	}

	@PostMapping("/switch-tenant")
	fun switchTenant(@RequestParam tenantId: Long): AuthResponse =
		authService.switchTenant(currentUserId(), tenantId)

	@GetMapping("/me")
	fun me(): Map<String, Any?> {
		val jwt = SecurityUtils.currentJwt()
		return mapOf(
			"userId" to (jwt?.subject?.toLongOrNull()),
			"name" to jwt?.getClaim<String>("name"),
			"email" to jwt?.getClaim<String>("email"),
			"tenantId" to (jwt?.getClaim<Any>("tid")?.toString()?.toLongOrNull()),
		)
	}

	private fun currentUserId(): Long =
		SecurityUtils.currentUserId()
			?: throw ResponseStatusException(HttpStatus.UNAUTHORIZED)
}
