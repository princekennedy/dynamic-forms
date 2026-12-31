package com.example.eim.storage

import io.minio.BucketExistsArgs
import io.minio.MakeBucketArgs
import io.minio.MinioClient
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class MinioConfig(
	@Value("\${app.minio.endpoint}") private val endpoint: String,
	@Value("\${app.minio.access-key}") private val accessKey: String,
	@Value("\${app.minio.secret-key}") private val secretKey: String,
	@Value("\${app.minio.secure:false}") private val secure: Boolean,
	@Value("\${app.minio.bucket:eim-files}") val bucket: String,
) {

	@Bean
	fun minioClient(): MinioClient =
		MinioClient.builder()
			.endpoint(endpoint)
			.credentials(accessKey, secretKey)
			.build()

	@Bean
	fun minioBucketInitializer(client: MinioClient): MinioBucketInitializer =
		MinioBucketInitializer(client, bucket)
}

class MinioBucketInitializer(private val client: MinioClient, private val bucket: String) :
	org.springframework.boot.ApplicationRunner {
	override fun run(args: org.springframework.boot.ApplicationArguments) {
		try {
			if (!client.bucketExists(BucketExistsArgs.builder().bucket(bucket).build())) {
				client.makeBucket(MakeBucketArgs.builder().bucket(bucket).build())
			}
		} catch (e: Exception) {
			// MinIO may be unavailable at startup; uploads will fail until it is reachable.
		}
	}
}
