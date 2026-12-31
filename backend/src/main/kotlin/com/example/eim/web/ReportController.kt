package com.example.eim.web

import com.example.eim.model.domain.Report
import com.example.eim.service.ReportService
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
@RequestMapping("/api/reports")
class ReportController(private val service: ReportService) {

	@GetMapping
	fun all(@RequestParam(required = false) formId: Long?) =
		formId?.let { service.all().filter { it.formId == formId } } ?: service.all()

	@GetMapping("/{id}")
	fun get(@PathVariable id: Long) = service.get(id)

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	fun create(@RequestBody report: Report) = service.create(report)

	@PutMapping("/{id}")
	fun update(@PathVariable id: Long, @RequestBody report: Report) = service.update(id, report)

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	fun delete(@PathVariable id: Long) = service.delete(id)
}
