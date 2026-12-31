package com.example.eim.web

import com.example.eim.model.domain.Form
import com.example.eim.service.FormService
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
@RequestMapping("/api/forms")
class FormController(private val service: FormService) {

	@GetMapping
	fun all(@RequestParam(required = false) categoryId: Long?) =
		categoryId?.let { service.all().filter { it.formCategoryId == categoryId } } ?: service.all()

	@GetMapping("/{id}")
	fun get(@PathVariable id: Long) = service.get(id)

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	fun create(@RequestBody form: Form) = service.create(form)

	@PutMapping("/{id}")
	fun update(@PathVariable id: Long, @RequestBody form: Form) = service.update(id, form)

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	fun delete(@PathVariable id: Long) = service.delete(id)
}
