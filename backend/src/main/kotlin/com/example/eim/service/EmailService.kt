package com.example.eim.service

import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.mail.SimpleMailMessage
import org.springframework.mail.javamail.JavaMailSender
import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Service

@Service
class EmailService(
	private val mailSender: JavaMailSender,
	@Value("\${app.mail.from:noreply@eim.local}") private val from: String,
	@Value("\${app.mail.enabled:true}") private val enabled: Boolean,
) {

	private val log = LoggerFactory.getLogger(javaClass)

	@Async
	fun send(to: String, subject: String, text: String) {
		if (!enabled) {
			log.info("[email disabled] to={} subject={}", to, subject)
			return
		}
		try {
			val message = SimpleMailMessage().apply {
				this.from = this@EmailService.from
				setTo(to)
				setSubject(subject)
				setText(text)
			}
			mailSender.send(message)
		} catch (e: Exception) {
			log.error("Failed to send email to {}: {}", to, e.message)
		}
	}

	fun sendWelcome(email: String, name: String) =
		send(email, "Welcome to EIM", "Hi $name,\n\nYour EIM account has been created. You can now sign in.")

	fun sendOtp(email: String, code: String, purpose: String) =
		send(
			email,
			"Your EIM verification code",
			"Your verification code is: $code\n\nIt expires in 10 minutes. If you did not request this, ignore this email.",
		)

	fun sendPasswordResetConfirm(email: String) =
		send(email, "EIM password updated", "Your password was changed successfully. If this was not you, contact support immediately.")
}
