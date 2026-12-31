package com.example.eim.repo

import com.example.eim.model.domain.Form
import com.example.eim.model.domain.FormCategory
import com.example.eim.model.domain.FormResponse
import com.example.eim.model.domain.Input
import com.example.eim.model.domain.InputResponse
import com.example.eim.model.domain.InputType
import com.example.eim.model.domain.Option
import com.example.eim.model.domain.Report
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface FormCategoryRepository : JpaRepository<FormCategory, Long>

@Repository
interface FormRepository : JpaRepository<Form, Long> {
	fun findByFormCategoryId(categoryId: Long): List<Form>
}

@Repository
interface InputTypeRepository : JpaRepository<InputType, Long> {
	fun findByParentTypeId(parentTypeId: Long): List<InputType>
}

@Repository
interface InputRepository : JpaRepository<Input, Long> {
	fun findByFormIdOrderByPosition(formId: Long): List<Input>
}

@Repository
interface OptionRepository : JpaRepository<Option, Long> {
	fun findByEntityIdAndEntityType(entityId: Long, entityType: String): List<Option>
}

@Repository
interface FormResponseRepository : JpaRepository<FormResponse, Long> {
	fun findByFormId(formId: Long): List<FormResponse>
}

@Repository
interface InputResponseRepository : JpaRepository<InputResponse, Long> {
	fun findByFormResponseId(formResponseId: Long): List<InputResponse>
}

@Repository
interface ReportRepository : JpaRepository<Report, Long>
