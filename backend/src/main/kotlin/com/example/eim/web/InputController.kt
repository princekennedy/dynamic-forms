package com.example.eim.web

import com.example.eim.model.domain.Input
import com.example.eim.model.domain.InputType
import com.example.eim.service.InputService
import com.example.eim.service.InputTypeService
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
@RequestMapping("/api/input-types")
class InputTypeController(private val service: InputTypeService) {

	@GetMapping
	fun all(@RequestParam(required = false) parentId: Long?) =
		parentId?.let { service.all().filter { it.parentTypeId == parentId } } ?: service.all()

	@GetMapping("/{id}")
	fun get(@PathVariable id: Long) = service.get(id)

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	fun create(@RequestBody inputType: InputType) = service.create(inputType)

	@PutMapping("/{id}")
	fun update(@PathVariable id: Long, @RequestBody inputType: InputType) = service.update(id, inputType)

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	fun delete(@PathVariable id: Long) = service.delete(id)
}

@RestController
@RequestMapping("/api/inputs")
class InputController(private val service: InputService) {

	@GetMapping
	fun all(@RequestParam(required = false) formId: Long?) =
		formId?.let { service.all().filter { it.formId == formId } } ?: service.all()

	@GetMapping("/{id}")
	fun get(@PathVariable id: Long) = service.get(id)

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	fun create(@RequestBody input: Input) = service.create(input)

	@PutMapping("/{id}")
	fun update(@PathVariable id: Long, @RequestBody input: Input) = service.update(id, input)

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	fun delete(@PathVariable id: Long) = service.delete(id)
}
