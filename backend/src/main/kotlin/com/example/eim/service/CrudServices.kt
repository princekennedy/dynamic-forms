package com.example.eim.service

import com.example.eim.model.domain.Account
import com.example.eim.model.domain.ActiveConfig
import com.example.eim.model.domain.App
import com.example.eim.model.domain.Approval
import com.example.eim.model.domain.BlockchainTransaction
import com.example.eim.model.domain.Branch
import com.example.eim.model.domain.ChatMessage
import com.example.eim.model.domain.City
import com.example.eim.model.domain.Country
import com.example.eim.model.domain.Department
import com.example.eim.model.domain.Form
import com.example.eim.model.domain.FormCategory
import com.example.eim.model.domain.FormResponse
import com.example.eim.model.domain.Input
import com.example.eim.model.domain.InputResponse
import com.example.eim.model.domain.InputType
import com.example.eim.model.domain.LanguageLine
import com.example.eim.model.domain.Navigation
import com.example.eim.model.domain.Notification
import com.example.eim.model.domain.Option
import com.example.eim.model.domain.Position
import com.example.eim.model.domain.Post
import com.example.eim.model.domain.Reaction
import com.example.eim.model.domain.Report
import com.example.eim.model.domain.Shortcut
import com.example.eim.model.domain.Tenant
import com.example.eim.model.domain.Town
import com.example.eim.model.domain.Transaction
import com.example.eim.model.public.User
import com.example.eim.repo.AccountRepository
import com.example.eim.repo.ActiveConfigRepository
import com.example.eim.repo.AppRepository
import com.example.eim.repo.ApprovalRepository
import com.example.eim.repo.BlockchainTransactionRepository
import com.example.eim.repo.BranchRepository
import com.example.eim.repo.ChatMessageRepository
import com.example.eim.repo.CityRepository
import com.example.eim.repo.CountryRepository
import com.example.eim.repo.DepartmentRepository
import com.example.eim.repo.FormCategoryRepository
import com.example.eim.repo.FormRepository
import com.example.eim.repo.FormResponseRepository
import com.example.eim.repo.InputRepository
import com.example.eim.repo.InputResponseRepository
import com.example.eim.repo.InputTypeRepository
import com.example.eim.repo.LanguageLineRepository
import com.example.eim.repo.NavigationRepository
import com.example.eim.repo.NotificationRepository
import com.example.eim.repo.OptionRepository
import com.example.eim.repo.PositionRepository
import com.example.eim.repo.PostRepository
import com.example.eim.repo.ReactionRepository
import com.example.eim.repo.ReportRepository
import com.example.eim.repo.ShortcutRepository
import com.example.eim.repo.TenantRepository
import com.example.eim.repo.TownRepository
import com.example.eim.repo.TransactionRepository
import com.example.eim.repo.UserRepository
import org.springframework.stereotype.Service

// --- Core form definition ---
@Service class FormCategoryService(r: FormCategoryRepository) : CrudService<FormCategory, FormCategoryRepository>(r)
@Service class FormService(r: FormRepository) : CrudService<Form, FormRepository>(r)
@Service class InputTypeService(r: InputTypeRepository) : CrudService<InputType, InputTypeRepository>(r)
@Service class InputService(r: InputRepository) : CrudService<Input, InputRepository>(r)
@Service class OptionService(r: OptionRepository) : CrudService<Option, OptionRepository>(r)

// --- Responses ---
@Service class FormResponseService(r: FormResponseRepository) : CrudService<FormResponse, FormResponseRepository>(r)
@Service class InputResponseService(r: InputResponseRepository) : CrudService<InputResponse, InputResponseRepository>(r)

// --- Reports ---
@Service class ReportService(r: ReportRepository) : CrudService<Report, ReportRepository>(r)

// --- Organization ---
@Service class BranchService(r: BranchRepository) : CrudService<Branch, BranchRepository>(r)
@Service class DepartmentService(r: DepartmentRepository) : CrudService<Department, DepartmentRepository>(r)
@Service class PositionService(r: PositionRepository) : CrudService<Position, PositionRepository>(r)
@Service class CityService(r: CityRepository) : CrudService<City, CityRepository>(r)
@Service class CountryService(r: CountryRepository) : CrudService<Country, CountryRepository>(r)
@Service class TownService(r: TownRepository) : CrudService<Town, TownRepository>(r)
@Service class TenantRecordService(r: TenantRepository) : CrudService<Tenant, TenantRepository>(r)

// --- Content / social ---
@Service class PostService(r: PostRepository) : CrudService<Post, PostRepository>(r)
@Service class ReactionService(r: ReactionRepository) : CrudService<Reaction, ReactionRepository>(r)
@Service class ShortcutService(r: ShortcutRepository) : CrudService<Shortcut, ShortcutRepository>(r)
@Service class NavigationService(r: NavigationRepository) : CrudService<Navigation, NavigationRepository>(r)
@Service class AppService(r: AppRepository) : CrudService<App, AppRepository>(r)
@Service class LanguageLineService(r: LanguageLineRepository) : CrudService<LanguageLine, LanguageLineRepository>(r)

// --- System / accounting / chat ---
@Service class ActiveConfigService(r: ActiveConfigRepository) : CrudService<ActiveConfig, ActiveConfigRepository>(r)
@Service class ApprovalService(r: ApprovalRepository) : CrudService<Approval, ApprovalRepository>(r)
@Service class AccountService(r: AccountRepository) : CrudService<Account, AccountRepository>(r)
@Service class TransactionService(r: TransactionRepository) : CrudService<Transaction, TransactionRepository>(r)
@Service class BlockchainTransactionService(r: BlockchainTransactionRepository) : CrudService<BlockchainTransaction, BlockchainTransactionRepository>(r)
@Service class NotificationService(r: NotificationRepository) : CrudService<Notification, NotificationRepository>(r)
@Service class ChatMessageService(r: ChatMessageRepository) : CrudService<ChatMessage, ChatMessageRepository>(r)

// --- Public schema ---
@Service
class UserService(
	r: UserRepository,
	private val passwordEncoder: org.springframework.security.crypto.password.PasswordEncoder,
) : CrudService<User, UserRepository>(r) {
	override fun create(entity: User): User {
		if (!entity.passwordHash.startsWith("\$2")) {
			entity.passwordHash = passwordEncoder.encode(entity.passwordHash) ?: ""
		}
		return super.create(entity)
	}
}
