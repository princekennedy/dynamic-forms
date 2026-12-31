package com.example.eim.model.domain

import com.example.eim.model.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant
import java.util.UUID

/** Per-schema tenant record (registry lives in public.landlord_tenant). */
@Entity
@Table(name = "tenant")
class Tenant : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
}

@Entity
@Table(name = "active_config")
class ActiveConfig : BaseEntity() {
	@Column(name = "\"key\"", nullable = false)
	var key: String = ""
	/** JSON config value */
	@Column(columnDefinition = "jsonb")
	var value: String? = null
	@Column(name = "entity_id")
	var entityId: Long? = null
	@Column(name = "entity_type")
	var entityType: String? = null
}

@Entity
@Table(name = "file")
class StoredFile : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	@Column(name = "file_name", nullable = false)
	var fileName: String = ""
	@Column(name = "mime_type")
	var mimeType: String? = null
	var size: Long? = null
	var path: String? = null
	@Column(name = "entity_id")
	var entityId: Long? = null
	@Column(name = "entity_type")
	var entityType: String? = null
}

@Entity
@Table(name = "approval")
class Approval : BaseEntity() {
	@Column(name = "entity_id", nullable = false)
	var entityId: Long = 0
	@Column(name = "entity_type", nullable = false)
	var entityType: String = ""
	var status: String? = null
	@Column(name = "approver_id")
	var approverId: Long? = null
	var comments: String? = null
}

@Entity
@Table(name = "account")
class Account : BaseEntity() {
	@Column(nullable = false)
	var name: String = ""
	@Column(nullable = false)
	var balance: BigDecimal = BigDecimal.ZERO
	var currency: String? = null
	@Column(name = "entity_id")
	var entityId: Long? = null
	@Column(name = "entity_type")
	var entityType: String? = null
}

@Entity
@Table(name = "\"transaction\"")
class Transaction : BaseEntity() {
	@Column(name = "account_id", nullable = false)
	var accountId: Long = 0
	@Column(nullable = false)
	var amount: BigDecimal = BigDecimal.ZERO
	@Column(nullable = false)
	var type: String = "" // credit | debit
	var reference: String? = null
	var description: String? = null
	@Column(name = "entity_id")
	var entityId: Long? = null
	@Column(name = "entity_type")
	var entityType: String? = null
}

@Entity
@Table(name = "blockchain_transaction")
class BlockchainTransaction : BaseEntity() {
	@Column(name = "tx_hash", nullable = false, unique = true)
	var txHash: String = ""
	@Column(nullable = false)
	var status: String = ""
	var amount: BigDecimal? = null
	@Column(name = "from_address")
	var fromAddress: String? = null
	@Column(name = "to_address")
	var toAddress: String? = null
	@Column(name = "entity_id")
	var entityId: Long? = null
	@Column(name = "entity_type")
	var entityType: String? = null
}

@Entity
@Table(name = "notification")
class Notification : BaseEntity() {
	var title: String? = null
	var body: String? = null
	var type: String? = null
	@Column(name = "read_at")
	var readAt: Instant? = null
	@Column(name = "user_id", nullable = false)
	var userId: Long = 0
	@Column(name = "entity_id")
	var entityId: Long? = null
	@Column(name = "entity_type")
	var entityType: String? = null
}

@Entity
@Table(name = "activity_log")
class ActivityLog {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	var id: Long? = null

	@Column(name = "log_name")
	var logName: String? = null

	var description: String? = null

	@Column(name = "subject_id")
	var subjectId: Long? = null

	@Column(name = "subject_type")
	var subjectType: String? = null

	@Column(name = "causer_id")
	var causerId: Long? = null

	@Column(name = "causer_type")
	var causerType: String? = null

	/** JSON extra properties */
	@Column(columnDefinition = "jsonb")
	var properties: String? = null

	@Column(name = "batch_uuid")
	var batchUuid: UUID? = null

	var event: String? = null

	@Column(name = "tenant_id")
	var tenantId: Long? = null

	@Column(name = "created_at", nullable = false)
	var createdAt: Instant = Instant.now()
}

@Entity
@Table(name = "chatify_message")
class ChatMessage : BaseEntity() {
	@Column(name = "from_id", nullable = false)
	var fromId: Long = 0
	@Column(name = "to_id", nullable = false)
	var toId: Long = 0
	@Column(nullable = false, columnDefinition = "text")
	var body: String = ""
	@Column(nullable = false)
	var seen: Boolean = false
}

@Entity
@Table(name = "chatify_favorite")
class ChatFavorite {

	@jakarta.persistence.EmbeddedId
	var id: ChatFavoriteId = ChatFavoriteId()
}

@jakarta.persistence.Embeddable
class ChatFavoriteId : java.io.Serializable {
	@Column(name = "user_id")
	var userId: Long = 0
	@Column(name = "favorite_id")
	var favoriteId: Long = 0
	override fun equals(other: Any?) = other is ChatFavoriteId && userId == other.userId && favoriteId == other.favoriteId
	override fun hashCode() = 31 * userId.hashCode() + favoriteId.hashCode()
}

@Entity
@Table(name = "job")
class Job {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	var id: Long? = null

	@Column(nullable = false)
	var queue: String = ""

	@Column(nullable = false, columnDefinition = "text")
	var payload: String = ""

	@Column(nullable = false)
	var attempts: Int = 0

	@Column(name = "reserved_at")
	var reservedAt: Instant? = null

	@Column(name = "available_at", nullable = false)
	var availableAt: Instant = Instant.now()

	@Column(name = "created_at", nullable = false)
	var createdAt: Instant = Instant.now()
}

@Entity
@Table(name = "failed_job")
class FailedJob {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	var id: Long? = null

	@Column(nullable = false, unique = true)
	var uuid: String = UUID.randomUUID().toString()

	var connection: String = ""

	var queue: String = ""

	@Column(nullable = false, columnDefinition = "text")
	var payload: String = ""

	@Column(nullable = false, columnDefinition = "text")
	var exception: String = ""

	@Column(name = "failed_at", nullable = false)
	var failedAt: Instant = Instant.now()
}
