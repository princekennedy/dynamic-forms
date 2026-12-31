package com.example.eim.config

import org.springframework.jdbc.datasource.DelegatingDataSource
import java.sql.Connection

/**
 * Wraps the pooled DataSource so every borrowed JDBC connection gets its
 * Postgres search_path pointed at the current tenant's schema (falling back
 * to `public` for landlord/user tables that live there).
 */
class TenantSchemaDataSource(
	private val delegate: javax.sql.DataSource,
	private val tenantContext: TenantContext,
	private val publicSchema: String,
) : DelegatingDataSource(delegate) {

	override fun getConnection(): Connection = applyTenantSchema(super.getConnection())

	override fun getConnection(username: String, password: String): Connection =
		applyTenantSchema(super.getConnection(username, password))

	private fun applyTenantSchema(connection: Connection): Connection {
		val schema = tenantContext.currentTenantSchema()
		val searchPath = if (schema != null) "$schema, \"$publicSchema\"" else "\"$publicSchema\""
		connection.createStatement().use { it.execute("SET search_path TO $searchPath") }
		return connection
	}
}
