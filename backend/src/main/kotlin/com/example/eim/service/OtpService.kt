package com.example.eim.service

import com.example.eim.model.public.Otp
import com.example.eim.model.public.OtpPurpose
import com.example.eim.repo.OtpRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException
import java.security.SecureRandom
import java.time.Instant
import java.time.temporal.ChronoUnit

@Service
class OtpService(
	private val otps: OtpRepository,
	private val emailService: EmailService,
) {

	private val random = SecureRandom()

	companion object {
		const val OTP_TTL_MINUTES = 10L
		const val MAX_ATTEMPTS = 5
	}

	@Transactional
	fun issue(email: String, purpose: OtpPurpose, sendEmail: Boolean = true): String {
		// Invalidate previous unused codes for the same purpose
		otps.findTopByEmailAndPurposeAndConsumedAtIsNullOrderByCreatedAtDesc(email, purpose)?.let {
			it.consumedAt = Instant.now()
			otps.save(it)
		}
		val code = "%06d".format(random.nextInt(1_000_000))
		otps.save(Otp().apply {
			this.email = email
			this.code = code
			this.purpose = purpose
			expiresAt = Instant.now().plus(OTP_TTL_MINUTES, ChronoUnit.MINUTES)
		})
		if (sendEmail) emailService.sendOtp(email, code, purpose.name)
		return code
	}

	@Transactional
	fun verify(email: String, purpose: OtpPurpose, code: String) {
		val otp = otps.findTopByEmailAndPurposeAndConsumedAtIsNullOrderByCreatedAtDesc(email, purpose)
			?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "No active verification code — request a new one")
		if (otp.expiresAt.isBefore(Instant.now())) {
			throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Verification code expired")
		}
		if (otp.attempts >= MAX_ATTEMPTS) {
			otp.consumedAt = Instant.now()
			otps.save(otp)
			throw ResponseStatusException(HttpStatus.TOO_MANY_REQUESTS, "Too many attempts — request a new code")
		}
		if (otp.code != code) {
			otp.attempts += 1
			otps.save(otp)
			throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid verification code")
		}
		otp.consumedAt = Instant.now()
		otps.save(otp)
	}
}
