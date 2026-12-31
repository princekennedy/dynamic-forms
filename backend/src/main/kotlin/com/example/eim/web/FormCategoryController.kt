package com.example.eim.web

import com.example.eim.model.domain.FormCategory
import com.example.eim.service.FormCategoryService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/form-categories")
class FormCategoryController(private val service: FormCategoryService) {

	@GetMapping
	fun all() = service.all()

	@GetMapping("/{id}")
	fun get(@PathVariable id: Long) = service.get(id)

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	fun create(@RequestBody category: FormCategory) = service.create(category)

	@PutMapping("/{id}")
	fun update(@PathVariable id: Long, @RequestBody category: FormCategory) = service.update(id, category)

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	fun delete(@PathVariable id: Long) = service.delete(id)
}
