package com.example.eim.service

import com.example.eim.model.BaseEntity
import com.example.eim.config.SecurityUtils
import org.springframework.beans.BeanUtils
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.http.HttpStatus
import org.springframework.web.server.ResponseStatusException
import java.time.Instant

/**
 * Generic CRUD service for [BaseEntity] resources: list, get, create,
 * update (full replace via property copy), soft delete.
 */
open class CrudService<E : BaseEntity, R : JpaRepository<E, Long>>(protected val repo: R) {

	open fun all(): List<E> = repo.findAll()

	open fun get(id: Long): E =
		repo.findById(id).orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found: $id") }

	open fun create(entity: E): E {
		stamp(entity, isNew = true)
		return repo.save(entity)
	}

	open fun update(id: Long, entity: E): E {
		val existing = get(id)
		BeanUtils.copyProperties(entity, existing, "id", "createdAt", "createdBy", "tenantId", "deletedAt")
		stamp(existing, isNew = false)
		return repo.save(existing)
	}

	open fun delete(id: Long) {
		val existing = get(id)
		existing.deletedAt = Instant.now()
		repo.save(existing)
	}

	protected open fun stamp(entity: E, isNew: Boolean) {
		val uid = SecurityUtils.currentUserId()
		entity.updatedBy = uid
		if (isNew) entity.createdBy = uid
	}
}
