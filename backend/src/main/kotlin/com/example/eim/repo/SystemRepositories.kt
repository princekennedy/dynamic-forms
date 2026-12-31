package com.example.eim.repo

import com.example.eim.model.domain.Account
import com.example.eim.model.domain.ActiveConfig
import com.example.eim.model.domain.ActivityLog
import com.example.eim.model.domain.Approval
import com.example.eim.model.domain.BlockchainTransaction
import com.example.eim.model.domain.ChatFavorite
import com.example.eim.model.domain.ChatFavoriteId
import com.example.eim.model.domain.ChatMessage
import com.example.eim.model.domain.FailedJob
import com.example.eim.model.domain.Job
import com.example.eim.model.domain.Notification
import com.example.eim.model.domain.StoredFile
import com.example.eim.model.domain.Tenant
import com.example.eim.model.domain.Transaction
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TenantRepository : JpaRepository<Tenant, Long>

@Repository
interface ActiveConfigRepository : JpaRepository<ActiveConfig, Long> {
	fun findByKey(key: String): List<ActiveConfig>
}

@Repository
interface StoredFileRepository : JpaRepository<StoredFile, Long> {
	fun findByEntityIdAndEntityType(entityId: Long, entityType: String): List<StoredFile>
}

@Repository
interface ApprovalRepository : JpaRepository<Approval, Long>

@Repository
interface AccountRepository : JpaRepository<Account, Long>

@Repository
interface TransactionRepository : JpaRepository<Transaction, Long>

@Repository
interface BlockchainTransactionRepository : JpaRepository<BlockchainTransaction, Long>

@Repository
interface NotificationRepository : JpaRepository<Notification, Long> {
	fun findByUserId(userId: Long): List<Notification>
}

@Repository
interface ActivityLogRepository : JpaRepository<ActivityLog, Long>

@Repository
interface ChatMessageRepository : JpaRepository<ChatMessage, Long> {
	fun findByFromIdOrToId(fromId: Long, toId: Long): List<ChatMessage>
}

@Repository
interface ChatFavoriteRepository : JpaRepository<ChatFavorite, ChatFavoriteId>

@Repository
interface JobRepository : JpaRepository<Job, Long>

@Repository
interface FailedJobRepository : JpaRepository<FailedJob, Long>
