package com.example.eim.bootstrap

import com.example.eim.service.TenantService
import org.slf4j.LoggerFactory
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.stereotype.Component

/** Provisions schemas for tenants that already exist in the registry. */
@Component
class TenantSchemaInitializer(private val tenantService: TenantService) : ApplicationRunner {

	private val log = LoggerFactory.getLogger(javaClass)

	override fun run(args: ApplicationArguments) {
		tenantService.all().forEach { tenant ->
			try {
				tenantService.provisionSchema(tenant.id!!)
			} catch (e: Exception) {
				log.warn("Failed to provision schema for tenant {}: {}", tenant.id, e.message)
			}
		}
	}
}
