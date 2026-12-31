package com.example.eim.config

import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.oauth2.jwt.Jwt

object SecurityUtils {

	fun currentUserId(): Long? {
		val jwt = SecurityContextHolder.getContext().authentication?.principal as? Jwt
		return jwt?.subject?.toLongOrNull()
	}

	fun currentJwt(): Jwt? =
		SecurityContextHolder.getContext().authentication?.principal as? Jwt
}
