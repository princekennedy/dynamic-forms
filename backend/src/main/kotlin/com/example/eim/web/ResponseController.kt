package com.example.eim.web

import com.example.eim.model.domain.FormResponse
import com.example.eim.model.domain.InputResponse
import com.example.eim.service.FormResponseService
import com.example.eim.service.InputResponseService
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
@RequestMapping("/api/form-responses")
class FormResponseController(private val service: FormResponseService) {

	@GetMapping
	fun all(@RequestParam(required = false) formId: Long?) =
		formId?.let { service.all().filter { it.formId == formId } } ?: service.all()

	@GetMapping("/{id}")
	fun get(@PathVariable id: Long) = service.get(id)

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	fun create(@RequestBody response: FormResponse) = service.create(response)

	@PutMapping("/{id}")
	fun update(@PathVariable id: Long, @RequestBody response: FormResponse) = service.update(id, response)

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	fun delete(@PathVariable id: Long) = service.delete(id)
}

@RestController
@RequestMapping("/api/input-responses")
class InputResponseController(private val service: InputResponseService) {

	@GetMapping
	fun all(@RequestParam(required = false) formResponseId: Long?) =
		formResponseId?.let { service.all().filter { it.formResponseId == formResponseId } } ?: service.all()

	@GetMapping("/{id}")
	fun get(@PathVariable id: Long) = service.get(id)

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	fun create(@RequestBody response: InputResponse) = service.create(response)

	@PutMapping("/{id}")
	fun update(@PathVariable id: Long, @RequestBody response: InputResponse) = service.update(id, response)

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	fun delete(@PathVariable id: Long) = service.delete(id)
}
