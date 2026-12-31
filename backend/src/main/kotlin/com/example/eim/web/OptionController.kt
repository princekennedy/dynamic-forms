package com.example.eim.web

import com.example.eim.model.domain.Option
import com.example.eim.service.OptionService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/options")
class OptionController(private val service: OptionService) {

	@GetMapping
	fun all(
		@RequestParam(required = false) entityId: Long?,
		@RequestParam(required = false) entityType: String?,
	) = if (entityId != null && entityType != null) {
		service.all().filter { it.entityId == entityId && it.entityType == entityType }
	} else service.all()

	@GetMapping("/{id}")
	fun get(@PathVariable id: Long) = service.get(id)

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	fun create(@RequestBody option: Option) = service.create(option)

	@PutMapping("/{id}")
	fun update(@PathVariable id: Long, @RequestBody option: Option) = service.update(id, option)

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	fun delete(@PathVariable id: Long) = service.delete(id)
}
