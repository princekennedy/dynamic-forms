package com.example.eim.web

import com.example.eim.service.FileService
import org.springframework.core.io.InputStreamResource
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.multipart.MultipartFile

@RestController
@RequestMapping("/api/files")
class FileController(private val fileService: FileService) {

	@PostMapping(consumes = [MediaType.MULTIPART_FORM_DATA_VALUE])
	@ResponseStatus(HttpStatus.CREATED)
	fun upload(
		@RequestParam("file") file: MultipartFile,
		@RequestParam(required = false) entityId: Long?,
		@RequestParam(required = false) entityType: String?,
	) = fileService.upload(file, entityId, entityType)

	@GetMapping
	fun all() = fileService.all()

	@GetMapping("/{id}/download")
	fun download(@PathVariable id: Long): ResponseEntity<InputStreamResource> {
		val (mimeType, stream) = fileService.download(id)
		return ResponseEntity.ok()
			.contentType(MediaType.parseMediaType(mimeType))
			.header(HttpHeaders.CONTENT_DISPOSITION, "attachment")
			.body(InputStreamResource(stream))
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	fun delete(@PathVariable id: Long) = fileService.delete(id)
}
