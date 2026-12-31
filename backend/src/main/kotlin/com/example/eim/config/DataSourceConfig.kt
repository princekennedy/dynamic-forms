package com.example.eim.config

import com.zaxxer.hikari.HikariDataSource
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import org.springframework.core.env.Environment
import javax.sql.DataSource

@Configuration
class DataSourceConfig {

	@Bean
	fun rawDataSource(env: Environment): DataSource {
		return HikariDataSource().apply {
			jdbcUrl = env.getRequiredProperty("spring.datasource.url")
			username = env.getRequiredProperty("spring.datasource.username")
			password = env.getRequiredProperty("spring.datasource.password")
			driverClassName = env.getProperty("spring.datasource.driver-class-name")
			maximumPoolSize = env.getProperty("spring.datasource.hikari.maximum-pool-size", Int::class.java, 10)
		}
	}

	@Bean
	@Primary
	fun dataSource(
		rawDataSource: DataSource,
		tenantContext: TenantContext,
		@org.springframework.beans.factory.annotation.Value("\${app.tenant.default-schema:public}") publicSchema: String,
	): DataSource = TenantSchemaDataSource(rawDataSource, tenantContext, publicSchema)
}
