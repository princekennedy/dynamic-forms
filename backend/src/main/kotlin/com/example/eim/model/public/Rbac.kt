package com.example.eim.model.public

import com.example.eim.model.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "role")
class Role : BaseEntity() {

	@Column(nullable = false)
	var name: String = ""

	var description: String? = null
}

@Entity
@Table(name = "permission")
class Permission : BaseEntity() {

	@Column(nullable = false, unique = true)
	var name: String = ""

	@Column(name = "guard_name")
	var guardName: String = "api"

	var description: String? = null
}

@Entity
@Table(name = "role_permission")
class RolePermission {

	@jakarta.persistence.EmbeddedId
	var id: RolePermissionId = RolePermissionId()
}

@jakarta.persistence.Embeddable
class RolePermissionId : java.io.Serializable {
	@Column(name = "role_id")
	var roleId: Long = 0
	@Column(name = "permission_id")
	var permissionId: Long = 0
	override fun equals(other: Any?) = other is RolePermissionId && roleId == other.roleId && permissionId == other.permissionId
	override fun hashCode() = 31 * roleId.hashCode() + permissionId.hashCode()
}

@Entity
@Table(name = "user_role")
class UserRole {

	@jakarta.persistence.EmbeddedId
	var id: UserRoleId = UserRoleId()
}

@jakarta.persistence.Embeddable
class UserRoleId : java.io.Serializable {
	@Column(name = "user_id")
	var userId: Long = 0
	@Column(name = "role_id")
	var roleId: Long = 0
	@Column(name = "tenant_id")
	var tenantId: Long? = null
	override fun equals(other: Any?) = other is UserRoleId && userId == other.userId && roleId == other.roleId && tenantId == other.tenantId
	override fun hashCode() = (31 * userId.hashCode() + roleId.hashCode()) * 31 + (tenantId?.hashCode() ?: 0)
}

@Entity
@Table(name = "personal_access_token")
class PersonalAccessToken : BaseEntity() {

	@Column(name = "tokenable_id", nullable = false)
	var tokenableId: Long = 0

	@Column(name = "tokenable_type", nullable = false)
	var tokenableType: String = "User"

	@Column(nullable = false)
	var name: String = ""

	@Column(nullable = false, unique = true)
	var token: String = ""

	/** JSON abilities list */
	@Column(columnDefinition = "jsonb")
	var abilities: String? = null

	@Column(name = "last_used_at")
	var lastUsedAt: Instant? = null

	@Column(name = "expires_at")
	var expiresAt: Instant? = null
}

@Entity
@Table(name = "password_reset")
class PasswordReset {

	@Id
	@Column(nullable = false)
	var email: String = ""

	@Column(nullable = false)
	var token: String = ""

	@Column(name = "created_at", nullable = false)
	var createdAt: Instant = Instant.now()
}
