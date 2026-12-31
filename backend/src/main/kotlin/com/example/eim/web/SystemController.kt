package com.example.eim.web

import com.example.eim.model.domain.Account
import com.example.eim.model.domain.ActiveConfig
import com.example.eim.model.domain.Approval
import com.example.eim.model.domain.BlockchainTransaction
import com.example.eim.model.domain.ChatMessage
import com.example.eim.model.domain.Notification
import com.example.eim.model.domain.Transaction
import com.example.eim.repo.ActivityLogRepository
import com.example.eim.repo.ChatFavoriteRepository
import com.example.eim.repo.FailedJobRepository
import com.example.eim.repo.JobRepository
import com.example.eim.service.AccountService
import com.example.eim.service.ActiveConfigService
import com.example.eim.service.ApprovalService
import com.example.eim.service.BlockchainTransactionService
import com.example.eim.service.ChatMessageService
import com.example.eim.service.NotificationService
import com.example.eim.service.TransactionService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

/** System-level endpoints: config, approvals, accounting, notifications, chat, jobs. */
@RestController
@RequestMapping("/api")
class SystemController(
	private val configs: ActiveConfigService,
	private val approvals: ApprovalService,
	private val accounts: AccountService,
	private val transactions: TransactionService,
	private val blockchainTransactions: BlockchainTransactionService,
	private val notifications: NotificationService,
	private val chats: ChatMessageService,
	private val activityLogs: ActivityLogRepository,
	private val jobs: JobRepository,
	private val failedJobs: FailedJobRepository,
	private val chatFavorites: ChatFavoriteRepository,
) {

	// --- active config ---
	@GetMapping("/configs") fun allConfigs() = configs.all()
	@GetMapping("/configs/{id}") fun config(@PathVariable id: Long) = configs.get(id)
	@PostMapping("/configs") @ResponseStatus(HttpStatus.CREATED) fun createConfig(@RequestBody e: ActiveConfig) = configs.create(e)
	@PutMapping("/configs/{id}") fun updateConfig(@PathVariable id: Long, @RequestBody e: ActiveConfig) = configs.update(id, e)
	@DeleteMapping("/configs/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteConfig(@PathVariable id: Long) = configs.delete(id)

	// --- approvals ---
	@GetMapping("/approvals") fun allApprovals() = approvals.all()
	@GetMapping("/approvals/{id}") fun approval(@PathVariable id: Long) = approvals.get(id)
	@PostMapping("/approvals") @ResponseStatus(HttpStatus.CREATED) fun createApproval(@RequestBody e: Approval) = approvals.create(e)
	@PutMapping("/approvals/{id}") fun updateApproval(@PathVariable id: Long, @RequestBody e: Approval) = approvals.update(id, e)
	@DeleteMapping("/approvals/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteApproval(@PathVariable id: Long) = approvals.delete(id)

	// --- accounts ---
	@GetMapping("/accounts") fun allAccounts() = accounts.all()
	@GetMapping("/accounts/{id}") fun account(@PathVariable id: Long) = accounts.get(id)
	@PostMapping("/accounts") @ResponseStatus(HttpStatus.CREATED) fun createAccount(@RequestBody e: Account) = accounts.create(e)
	@PutMapping("/accounts/{id}") fun updateAccount(@PathVariable id: Long, @RequestBody e: Account) = accounts.update(id, e)
	@DeleteMapping("/accounts/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteAccount(@PathVariable id: Long) = accounts.delete(id)

	// --- transactions ---
	@GetMapping("/transactions") fun allTransactions() = transactions.all()
	@GetMapping("/transactions/{id}") fun transaction(@PathVariable id: Long) = transactions.get(id)
	@PostMapping("/transactions") @ResponseStatus(HttpStatus.CREATED) fun createTransaction(@RequestBody e: Transaction) = transactions.create(e)
	@PutMapping("/transactions/{id}") fun updateTransaction(@PathVariable id: Long, @RequestBody e: Transaction) = transactions.update(id, e)
	@DeleteMapping("/transactions/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteTransaction(@PathVariable id: Long) = transactions.delete(id)

	// --- blockchain transactions ---
	@GetMapping("/blockchain-transactions") fun allBlockchainTransactions() = blockchainTransactions.all()
	@GetMapping("/blockchain-transactions/{id}") fun blockchainTransaction(@PathVariable id: Long) = blockchainTransactions.get(id)
	@PostMapping("/blockchain-transactions") @ResponseStatus(HttpStatus.CREATED) fun createBlockchainTransaction(@RequestBody e: BlockchainTransaction) = blockchainTransactions.create(e)
	@PutMapping("/blockchain-transactions/{id}") fun updateBlockchainTransaction(@PathVariable id: Long, @RequestBody e: BlockchainTransaction) = blockchainTransactions.update(id, e)
	@DeleteMapping("/blockchain-transactions/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteBlockchainTransaction(@PathVariable id: Long) = blockchainTransactions.delete(id)

	// --- notifications ---
	@GetMapping("/notifications") fun allNotifications() = notifications.all()
	@GetMapping("/notifications/{id}") fun notification(@PathVariable id: Long) = notifications.get(id)
	@PostMapping("/notifications") @ResponseStatus(HttpStatus.CREATED) fun createNotification(@RequestBody e: Notification) = notifications.create(e)
	@PutMapping("/notifications/{id}") fun updateNotification(@PathVariable id: Long, @RequestBody e: Notification) = notifications.update(id, e)
	@DeleteMapping("/notifications/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteNotification(@PathVariable id: Long) = notifications.delete(id)

	// --- chat ---
	@GetMapping("/chat/messages") fun allMessages() = chats.all()
	@GetMapping("/chat/messages/{id}") fun message(@PathVariable id: Long) = chats.get(id)
	@PostMapping("/chat/messages") @ResponseStatus(HttpStatus.CREATED) fun sendMessage(@RequestBody e: ChatMessage) = chats.create(e)
	@PutMapping("/chat/messages/{id}") fun updateMessage(@PathVariable id: Long, @RequestBody e: ChatMessage) = chats.update(id, e)
	@DeleteMapping("/chat/messages/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteMessage(@PathVariable id: Long) = chats.delete(id)

	@GetMapping("/chat/favorites") fun allFavorites() = chatFavorites.findAll()

	// --- read-only system tables ---
	@GetMapping("/activity-logs") fun allActivityLogs() = activityLogs.findAll()
	@GetMapping("/jobs") fun allJobs() = jobs.findAll()
	@GetMapping("/failed-jobs") fun allFailedJobs() = failedJobs.findAll()
}
