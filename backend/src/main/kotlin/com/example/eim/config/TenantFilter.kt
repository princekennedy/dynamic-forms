package com.example.eim.config

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.web.filter.OncePerRequestFilter

/**
 * Resolves the active tenant for the request:
 * 1. `X-Tenant-Id` header (explicit override)
 * 2. `tid` claim of the authenticated JWT
 * 3. otherwise the default (public) schema
 */
class TenantFilter(private val tenantContext: TenantContext) : OncePerRequestFilter() {

	override fun doFilterInternal(
		request: HttpServletRequest,
		response: HttpServletResponse,
		filterChain: FilterChain,
	) {
		try {
			resolveTenant(request)?.let { tenantContext.setTenantId(it) }
			filterChain.doFilter(request, response)
		} finally {
			tenantContext.clear()
			SecurityContextHolder.clearContext()
		}
	}

	private fun resolveTenant(request: HttpServletRequest): Long? {
		request.getHeader("X-Tenant-Id")?.toLongOrNull()?.let { return it }
		val auth = SecurityContextHolder.getContext().authentication
		val jwt = auth?.principal as? Jwt ?: return null
		// JWT numeric claims deserialize as Int/Long depending on magnitude — normalize via string
		return jwt.getClaim<Any>("tid")?.toString()?.toLongOrNull()
	}
}
