package com.example.eim.repo

import com.example.eim.model.public.LandlordTenant
import com.example.eim.model.public.Otp
import com.example.eim.model.public.OtpPurpose
import com.example.eim.model.public.User
import com.example.eim.model.public.UserTenant
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : JpaRepository<User, Long> {
	fun findByEmail(email: String): User?
	fun findByActiveTenantId(tenantId: Long): List<User>
}

@Repository
interface UserTenantRepository : JpaRepository<UserTenant, Long> {
	fun findByUserId(userId: Long): List<UserTenant>
	fun findByUserIdAndTenantRefId(userId: Long, tenantRefId: Long): UserTenant?
}

@Repository
interface LandlordTenantRepository : JpaRepository<LandlordTenant, Long> {
	fun findByDomain(domain: String): LandlordTenant?
}

@Repository
interface OtpRepository : JpaRepository<Otp, Long> {
	fun findTopByEmailAndPurposeAndConsumedAtIsNullOrderByCreatedAtDesc(
		email: String,
		purpose: OtpPurpose,
	): Otp?
}
