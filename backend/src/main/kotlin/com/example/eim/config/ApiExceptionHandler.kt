package com.example.eim.config

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.server.ResponseStatusException
import java.time.Instant

data class ApiError(
	val timestamp: Instant = Instant.now(),
	val status: Int,
	val error: String,
	val message: String?,
	val path: String?,
)

@RestControllerAdvice
class ApiExceptionHandler {

	@ExceptionHandler(ResponseStatusException::class)
	fun handleStatus(ex: ResponseStatusException): ResponseEntity<ApiError> {
		val status = ex.statusCode
		return ResponseEntity.status(status).body(
			ApiError(
				status = status.value(),
				error = org.springframework.http.HttpStatus.resolve(status.value())?.reasonPhrase ?: "Error",
				message = ex.reason,
				path = null,
			),
		)
	}

	@ExceptionHandler(MethodArgumentNotValidException::class)
	fun handleValidation(ex: MethodArgumentNotValidException): ResponseEntity<ApiError> {
		val message = ex.bindingResult.fieldErrors.joinToString("; ") { "${it.field}: ${it.defaultMessage}" }
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
			ApiError(status = 400, error = "Bad Request", message = message, path = null),
		)
	}
}
