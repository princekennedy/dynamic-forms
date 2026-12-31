package com.example.eim.model.public

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant

enum class OtpPurpose {
	FORGOT_PASSWORD,
	TWO_FACTOR_SETUP,
	TWO_FACTOR_LOGIN,
}

/** Single-use email OTP codes (public schema). */
@Entity
@Table(name = "otp")
class Otp {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	var id: Long? = null

	@Column(nullable = false)
	var email: String = ""

	@Column(nullable = false)
	var code: String = ""

	@Column(nullable = false)
	@jakarta.persistence.Enumerated(jakarta.persistence.EnumType.STRING)
	var purpose: OtpPurpose = OtpPurpose.FORGOT_PASSWORD

	@Column(name = "expires_at", nullable = false)
	var expiresAt: Instant = Instant.now()

	@Column(name = "consumed_at")
	var consumedAt: Instant? = null

	@Column(name = "attempts", nullable = false)
	var attempts: Int = 0

	@Column(name = "created_at", nullable = false)
	var createdAt: Instant = Instant.now()
}
