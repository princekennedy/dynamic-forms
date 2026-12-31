package com.example.eim.model.domain

import com.example.eim.model.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table

@Entity
@Table(name = "branch")
class Branch : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	var description: String? = null
	@Column(name = "department_id")
	var departmentId: Long? = null
	@Column(name = "position_id")
	var positionId: Long? = null
}

@Entity
@Table(name = "department")
class Department : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	var description: String? = null
	@Column(name = "branch_id")
	var branchId: Long? = null
}

@Entity
@Table(name = "position")
class Position : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	var description: String? = null
	@Column(name = "department_id")
	var departmentId: Long? = null
}

@Entity
@Table(name = "city")
class City : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	var description: String? = null
	@Column(name = "country_id")
	var countryId: Long? = null
}

@Entity
@Table(name = "country")
class Country : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	var description: String? = null
}

@Entity
@Table(name = "town")
class Town : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	var description: String? = null
	@Column(name = "city_id")
	var cityId: Long? = null
}
