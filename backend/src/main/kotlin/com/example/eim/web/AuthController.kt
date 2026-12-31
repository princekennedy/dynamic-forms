package com.example.eim.web

import com.example.eim.config.SecurityUtils
import com.example.eim.service.AuthResponse
import com.example.eim.service.AuthService
import com.example.eim.service.LoginRequest
import com.example.eim.service.RegisterRequest
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/auth")
class AuthController(private val authService: AuthService) {

	@PostMapping("/register")
	@ResponseStatus(HttpStatus.CREATED)
	fun register(@Valid @RequestBody request: RegisterRequest): AuthResponse =
		authService.register(request)

	@PostMapping("/login")
	fun login(@Valid @RequestBody request: LoginRequest): AuthResponse =
		authService.login(request)

	@PostMapping("/switch-tenant")
	fun switchTenant(@RequestParam tenantId: Long): AuthResponse {
		val userId = SecurityUtils.currentUserId()
			?: throw org.springframework.web.server.ResponseStatusException(HttpStatus.UNAUTHORIZED)
		return authService.switchTenant(userId, tenantId)
	}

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
}
