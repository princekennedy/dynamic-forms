package com.example.eim.model

import jakarta.persistence.Column
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.MappedSuperclass
import jakarta.persistence.PrePersist
import jakarta.persistence.PreUpdate
import java.time.Instant

@MappedSuperclass
abstract class BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	var id: Long? = null

	@Column(name = "tenant_id")
	var tenantId: Long? = null

	@Column(name = "created_by")
	var createdBy: Long? = null

	@Column(name = "updated_by")
	var updatedBy: Long? = null

	@Column(name = "created_at", nullable = false, updatable = false)
	var createdAt: Instant = Instant.now()

	@Column(name = "updated_at", nullable = false)
	var updatedAt: Instant = Instant.now()

	@Column(name = "deleted_at")
	var deletedAt: Instant? = null

	@PrePersist
	fun onCreate() {
		createdAt = Instant.now()
		updatedAt = createdAt
	}

	@PreUpdate
	fun onUpdate() {
		updatedAt = Instant.now()
	}
}
