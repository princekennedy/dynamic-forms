package com.example.eim.config

import com.nimbusds.jose.jwk.source.ImmutableSecret
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpMethod
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.oauth2.jose.jws.MacAlgorithm
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.jwt.JwtEncoder
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder
import org.springframework.security.oauth2.server.resource.web.authentication.BearerTokenAuthenticationFilter
import org.springframework.security.web.SecurityFilterChain
import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.cors.CorsConfigurationSource
import org.springframework.web.cors.UrlBasedCorsConfigurationSource
import java.nio.charset.StandardCharsets
import javax.crypto.spec.SecretKeySpec

@Configuration
@EnableWebSecurity
class SecurityConfig(private val tenantContext: TenantContext) {

	@Bean
	fun passwordEncoder(): PasswordEncoder = BCryptPasswordEncoder()

	@Bean
	fun jwtSecretKey(@Value("\${app.jwt.secret}") secret: String): SecretKeySpec {
		require(secret.length >= 32) { "app.jwt.secret must be at least 32 characters" }
		return SecretKeySpec(secret.toByteArray(StandardCharsets.UTF_8), "HmacSHA256")
	}

	@Bean
	fun jwtEncoder(key: SecretKeySpec): JwtEncoder =
		NimbusJwtEncoder(ImmutableSecret(key))

	@Bean
	fun jwtDecoder(key: SecretKeySpec): JwtDecoder =
		NimbusJwtDecoder.withSecretKey(key).macAlgorithm(MacAlgorithm.HS256).build()

	@Bean
	fun securityFilterChain(http: HttpSecurity, tenantFilter: TenantFilter): SecurityFilterChain {
		http
			.csrf { it.disable() }
			.cors { }
			.sessionManagement { it.sessionCreationPolicy(SessionCreationPolicy.STATELESS) }
			.authorizeHttpRequests { auth ->
				auth
					.requestMatchers(
						"/api/auth/**",
						"/v3/api-docs/**",
						"/swagger-ui/**",
						"/swagger-ui.html",
						"/actuator/health",
						"/actuator/info",
					).permitAll()
					.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
					.anyRequest().authenticated()
			}
			.oauth2ResourceServer { it.jwt { } }
			.addFilterAfter(tenantFilter, BearerTokenAuthenticationFilter::class.java)
		return http.build()
	}

	@Bean
	fun tenantFilter(): TenantFilter = TenantFilter(tenantContext)

	@Bean
	fun corsConfigurationSource(
		@Value("\${app.cors.allowed-origins:http://localhost:3000,http://localhost:5173,http://localhost:8080}")
		allowedOrigins: String,
	): CorsConfigurationSource {
		val origins = allowedOrigins.split(",").map { it.trim() }.filter { it.isNotEmpty() }
		val config = CorsConfiguration().apply {
			allowedOriginPatterns = origins
			allowedMethods = listOf("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
			allowedHeaders = listOf("*")
			allowCredentials = true
			exposedHeaders = listOf("Authorization", "Content-Disposition")
			maxAge = 3600
		}
		return UrlBasedCorsConfigurationSource().apply { registerCorsConfiguration("/**", config) }
	}
}
