package com.example.eim.repo

import com.example.eim.model.public.PasswordReset
import com.example.eim.model.public.Permission
import com.example.eim.model.public.PersonalAccessToken
import com.example.eim.model.public.Role
import com.example.eim.model.public.RolePermission
import com.example.eim.model.public.RolePermissionId
import com.example.eim.model.public.UserRole
import com.example.eim.model.public.UserRoleId
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface RoleRepository : JpaRepository<Role, Long> {
	fun findByName(name: String): Role?
}

@Repository
interface PermissionRepository : JpaRepository<Permission, Long> {
	fun findByName(name: String): Permission?
}

@Repository
interface RolePermissionRepository : JpaRepository<RolePermission, RolePermissionId>

@Repository
interface UserRoleRepository : JpaRepository<UserRole, UserRoleId> {
	fun findByIdUserId(userId: Long): List<UserRole>
}

@Repository
interface PersonalAccessTokenRepository : JpaRepository<PersonalAccessToken, Long>

@Repository
interface PasswordResetRepository : JpaRepository<PasswordReset, String>
