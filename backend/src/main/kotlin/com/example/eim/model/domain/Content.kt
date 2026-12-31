package com.example.eim.model.domain

import com.example.eim.model.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table

@Entity
@Table(name = "post")
class Post : BaseEntity() {
	@Column(nullable = false)
	var title: String = ""
	var body: String? = null
	@Column(name = "user_id", nullable = false)
	var userId: Long = 0
	@Column(name = "branch_id")
	var branchId: Long? = null
}

@Entity
@Table(name = "reaction")
class Reaction : BaseEntity() {
	@Column(name = "reactionable_id", nullable = false)
	var reactionableId: Long = 0
	@Column(name = "reactionable_type", nullable = false)
	var reactionableType: String = ""
	@Column(name = "user_id", nullable = false)
	var userId: Long = 0
	@Column(nullable = false)
	var type: String = ""
}

@Entity
@Table(name = "shortcut")
class Shortcut : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	@Column(nullable = false)
	var url: String = ""
	var icon: String? = null
	var position: Int? = null
	@Column(name = "user_id")
	var userId: Long? = null
}

@Entity
@Table(name = "navigation")
class Navigation : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	var route: String? = null
	var icon: String? = null
	var position: Int? = null
	@Column(name = "parent_id")
	var parentId: Long? = null
	@Column(name = "entity_id")
	var entityId: Long? = null
	@Column(name = "entity_type")
	var entityType: String? = null
}

@Entity
@Table(name = "app")
class App : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	var url: String? = null
	var icon: String? = null
	var position: Int? = null
	@Column(name = "parent_id")
	var parentId: Long? = null
	@Column(name = "entity_id")
	var entityId: Long? = null
	@Column(name = "entity_type")
	var entityType: String? = null
}

@Entity
@Table(name = "language_line")
class LanguageLine : BaseEntity() {
	@Column(name = "\"group\"", nullable = false)
	var group: String = ""
	@Column(name = "\"key\"", nullable = false)
	var key: String = ""
	/** JSON translations map */
	@Column(columnDefinition = "jsonb")
	var text: String? = null
}
