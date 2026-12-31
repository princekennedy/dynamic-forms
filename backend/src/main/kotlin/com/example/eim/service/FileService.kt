package com.example.eim.service

import com.example.eim.model.domain.StoredFile
import com.example.eim.repo.StoredFileRepository
import com.example.eim.storage.MinioConfig
import io.minio.GetObjectArgs
import io.minio.PutObjectArgs
import io.minio.RemoveObjectArgs
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.multipart.MultipartFile
import org.springframework.web.server.ResponseStatusException
import java.io.InputStream
import java.util.UUID

@Service
class FileService(
	private val files: StoredFileRepository,
	private val minio: io.minio.MinioClient,
	private val minioConfig: MinioConfig,
) : CrudService<StoredFile, StoredFileRepository>(files) {

	@Transactional
	fun upload(file: MultipartFile, entityId: Long?, entityType: String?): StoredFile {
		val objectName = "${UUID.randomUUID()}-${file.originalFilename?.replace(Regex("[^a-zA-Z0-9._-]"), "_")}"
		val bucket = minioConfig.bucket
		minio.putObject(
			PutObjectArgs.builder()
				.bucket(bucket)
				.`object`(objectName)
				.stream(file.inputStream, file.size, -1)
				.contentType(file.contentType)
				.build(),
		)
		return create(StoredFile().apply {
			name = file.originalFilename ?: objectName
			fileName = objectName
			size = file.size
			mimeType = file.contentType
			path = "$bucket/$objectName"
			this.entityId = entityId
			this.entityType = entityType
		})
	}

	fun download(id: Long): Pair<String, InputStream> {
		val stored = get(id)
		val stream = minio.getObject(
			GetObjectArgs.builder()
				.bucket(minioConfig.bucket)
				.`object`(stored.fileName)
				.build(),
		)
		return (stored.mimeType ?: "application/octet-stream") to stream
	}

	@Transactional
	override fun delete(id: Long) {
		val stored = get(id)
		try {
			minio.removeObject(
				RemoveObjectArgs.builder()
					.bucket(minioConfig.bucket)
					.`object`(stored.fileName)
					.build(),
			)
		} catch (e: Exception) {
			throw ResponseStatusException(HttpStatus.BAD_GATEWAY, "Failed to delete object from storage")
		}
		super.delete(id)
	}
}
