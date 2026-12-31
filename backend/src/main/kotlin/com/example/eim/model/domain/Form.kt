package com.example.eim.model.domain

import com.example.eim.model.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "form_category")
class FormCategory : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	var description: String? = null
	@Column(name = "form_category_id")
	var formCategoryId: Long? = null // parent category (self-ref)
}

@Entity
@Table(name = "form")
class Form : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	@Column(name = "input_number")
	var inputNumber: Int = 1
	@Column(name = "start_date")
	var startDate: Instant? = null
	@Column(name = "end_date")
	var endDate: Instant? = null
	@Column(name = "start_from")
	var startFrom: Int = 0
	@Column(name = "number_of_levels")
	var numberOfLevels: Int = 0
	var url: String? = null
	/** JSON approval workflow config */
	@Column(columnDefinition = "jsonb")
	var approvals: String? = null
	@Column(name = "quick_start")
	var quickStart: Boolean = false
	var description: String? = null
	@Column(name = "form_category_id")
	var formCategoryId: Long? = null
	@Column(name = "time_limit_minutes")
	var timeLimitMinutes: Int? = null
}

@Entity
@Table(name = "input_type")
class InputType : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	var label: String? = null
	var description: String? = null
	@Column(name = "parent_type_id")
	var parentTypeId: Long? = null
	@Column(name = "status_id")
	var statusId: Long? = null
}

@Entity
@Table(name = "\"input\"")
class Input : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	var label: String? = null
	var type: String? = null
	var classes: String? = null
	@Column(nullable = false)
	var required: Boolean = false
	/** JSON option values */
	@Column(columnDefinition = "jsonb")
	var values: String? = null
	/** JSON default value */
	@Column(name = "default_value", columnDefinition = "jsonb")
	var defaultValue: String? = null
	var description: String? = null
	@Column(name = "input_type_id")
	var inputTypeId: Long? = null
	@Column(name = "unique_value")
	var uniqueValue: Long? = null
	var position: Int? = null
	@Column(name = "form_id", nullable = false)
	var formId: Long = 0
}

@Entity
@Table(name = "option")
class Option : BaseEntity() {
	@Column(name = "\"key\"")
	var key: String? = null
	var value: String? = null
	@Column(name = "entity_id")
	var entityId: Long? = null
	@Column(name = "entity_type")
	var entityType: String? = null // e.g. "Input", "Form"
}
