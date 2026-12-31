package com.example.eim.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component

/**
 * Holds the Postgres schema name for the current request thread.
 * `null`/blank means the default (public) schema.
 */
@Component
class TenantContext(
	@Value("\${app.tenant.schema-prefix:tenant_}") private val schemaPrefix: String,
	@Value("\${app.tenant.default-schema:public}") private val defaultSchema: String,
) {
	private val holder = ThreadLocal<String?>()

	fun setTenantId(tenantId: Long?) {
		holder.set(tenantId?.let { schemaFor(it) })
	}

	fun setSchema(schema: String?) {
		holder.set(schema?.takeIf { it.isNotBlank() && it.matches(SCHEMA_PATTERN) }?.let { "\"$it\"" })
	}

	fun currentSchema(): String = holder.get() ?: "\"$defaultSchema\""

	fun currentTenantSchema(): String? = holder.get()

	fun clear() = holder.remove()

	fun schemaFor(tenantId: Long): String = "\"$schemaPrefix$tenantId\""

	companion object {
		private val SCHEMA_PATTERN = Regex("[a-zA-Z0-9_]+")
	}
}
