package com.example.eim.model.domain

import com.example.eim.model.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table

@Entity
@Table(name = "report")
class Report : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	@Column(name = "function_type", nullable = false)
	var functionType: String = ""
	/** JSON column definitions */
	@Column(columnDefinition = "jsonb")
	var columns: String? = null
	var description: String? = null
	@Column(name = "group_by")
	var groupBy: String? = null
	@Column(name = "with_user")
	var withUser: Boolean? = null
	@Column(name = "with_branch")
	var withBranch: Boolean? = null
	@Column(name = "with_position")
	var withPosition: Boolean? = null
	@Column(name = "with_department")
	var withDepartment: Boolean? = null
	@Column(name = "with_date")
	var withDate: Boolean? = null
	@Column(name = "with_counter")
	var withCounter: Boolean? = null
	@Column(name = "quick_start")
	var quickStart: Boolean = false
	@Column(name = "form_id", nullable = false)
	var formId: Long = 0
	@Column(name = "branch_id")
	var branchId: Long? = null
}
