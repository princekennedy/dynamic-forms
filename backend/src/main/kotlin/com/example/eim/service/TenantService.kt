package com.example.eim.service

import com.example.eim.model.public.LandlordTenant
import com.example.eim.model.public.User
import com.example.eim.model.public.UserTenant
import com.example.eim.repo.LandlordTenantRepository
import com.example.eim.repo.UserRepository
import com.example.eim.repo.UserTenantRepository
import org.springframework.http.HttpStatus
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException
import java.time.Instant

@Service
class TenantService(
	private val tenants: LandlordTenantRepository,
	private val jdbc: JdbcTemplate,
	@org.springframework.beans.factory.annotation.Value("\${app.tenant.schema-prefix:tenant_}")
	private val schemaPrefix: String,
) {

	fun all(): List<LandlordTenant> = tenants.findAll()

	fun get(id: Long): LandlordTenant =
		tenants.findById(id).orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Tenant not found") }

	@Transactional
	fun create(name: String, domain: String?): LandlordTenant {
		val tenant = tenants.save(LandlordTenant().apply {
			this.name = name
			this.domain = domain
		})
		provisionSchema(tenant.id!!)
		return tenant
	}

	fun delete(id: Long) {
		tenants.findById(id).ifPresent {
			it.deletedAt = Instant.now()
			tenants.save(it)
		} ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Tenant not found")
	}

	/** Creates the tenant schema and clones the operational table structure from public. */
	fun provisionSchema(tenantId: Long) {
		val schema = "$schemaPrefix$tenantId"
		jdbc.execute("CREATE SCHEMA IF NOT EXISTS \"$schema\"")
		OPERATIONAL_TABLES.forEach { table ->
			jdbc.execute(
				"""
				CREATE TABLE IF NOT EXISTS "$schema".$table
				(LIKE public.$table INCLUDING ALL)
				""".trimIndent(),
			)
		}
	}

	companion object {
		/** Operational tables cloned into each tenant schema. */
		val OPERATIONAL_TABLES = listOf(
			"form_category", "\"form\"", "\"input\"", "input_type", "option",
			"form_response", "input_response", "report",
			"branch", "department", "position", "city", "country", "town", "tenant",
			"post", "reaction", "shortcut", "navigation", "app", "language_line",
			"active_config", "\"file\"", "approval", "account", "\"transaction\"",
			"blockchain_transaction", "notification", "activity_log",
			"chatify_message", "chatify_favorite", "job", "failed_job",
		)
	}
}
