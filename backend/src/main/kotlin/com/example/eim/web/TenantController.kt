package com.example.eim.web

import com.example.eim.model.public.LandlordTenant
import com.example.eim.service.TenantService
import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

data class TenantRequest(
	@field:NotBlank val name: String,
	val domain: String? = null,
)

@RestController
@RequestMapping("/api/tenants")
class TenantController(private val tenantService: TenantService) {

	@GetMapping
	fun all() = tenantService.all()

	@GetMapping("/{id}")
	fun get(@PathVariable id: Long) = tenantService.get(id)

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	fun create(@Valid @RequestBody request: TenantRequest): LandlordTenant =
		tenantService.create(request.name, request.domain)

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	fun delete(@PathVariable id: Long) = tenantService.delete(id)
}
