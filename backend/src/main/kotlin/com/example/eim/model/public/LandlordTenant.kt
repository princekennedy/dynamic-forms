package com.example.eim.model.public

import com.example.eim.model.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table

/** Tenant registry living in the public schema. `id` drives the tenant schema name `tenant_<id>`. */
@Entity
@Table(name = "landlord_tenant")
class LandlordTenant : BaseEntity() {

	@Column(nullable = false)
	var name: String = ""

	@Column(unique = true)
	var domain: String? = null

	@Column(name = "\"database\"")
	var database: String? = null
}
