package com.example.eim.model.domain

import com.example.eim.model.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "form_response")
class FormResponse : BaseEntity() {
	@Column(name = "form_id")
	var formId: Long? = null
	@Column(name = "input_number")
	var inputNumber: Int = 1
	@Column(name = "start_from")
	var startFrom: Int = 0
	@Column(name = "number_of_levels")
	var numberOfLevels: Int = 0
	@Column(name = "start_date")
	var startDate: Instant? = null
	@Column(name = "end_date")
	var endDate: Instant? = null
	/** JSON denormalized snapshot of answers */
	@Column(columnDefinition = "jsonb")
	var data: String? = null
	var description: String? = null
	@Column(name = "branch_id")
	var branchId: Long? = null
	@Column(name = "time_limit_minutes")
	var timeLimitMinutes: Int? = null
}

@Entity
@Table(name = "input_response")
class InputResponse : BaseEntity() {
	@Column(name = "input_id", nullable = false)
	var inputId: Long = 0
	/** JSON answer value */
	@Column(columnDefinition = "jsonb")
	var value: String? = null
	@Column(name = "form_response_id", nullable = false)
	var formResponseId: Long = 0
	@Column(name = "branch_id")
	var branchId: Long? = null
}
