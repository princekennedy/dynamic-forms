package com.example.eim.model.public

import com.example.eim.model.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "\"user\"")
class User : BaseEntity() {

	@Column(nullable = false)
	var name: String = ""

	@Column(nullable = false, unique = true)
	var email: String = ""

	@Column(name = "password_hash", nullable = false)
	var passwordHash: String = ""

	var avatar: String? = null

	@Column(name = "messenger_color")
	var messengerColor: String? = null

	@Column(name = "dark_mode")
	var darkMode: Boolean = false

	@Column(nullable = false)
	var active: Boolean = true

	@Column(name = "two_factor_secret")
	var twoFactorSecret: String? = null

	@Column(name = "two_factor_recovery_codes")
	var twoFactorRecoveryCodes: String? = null

	@Column(name = "two_factor_confirmed_at")
	var twoFactorConfirmedAt: Instant? = null

	/** Currently active tenant (FK landlord_tenant.id). */
	@Column(name = "active_tenant_id")
	var activeTenantId: Long? = null
}

@Entity
@Table(name = "user_tenant")
class UserTenant : BaseEntity() {

	@Column(name = "user_id", nullable = false)
	var userId: Long = 0

	/** Membership tenant — mapped to `tenant_id` via [BaseEntity.tenantId]. */
	@Column(name = "is_default")
	var isDefault: Boolean = false
}
