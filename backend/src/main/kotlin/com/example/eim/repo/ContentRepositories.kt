package com.example.eim.repo

import com.example.eim.model.domain.App
import com.example.eim.model.domain.LanguageLine
import com.example.eim.model.domain.Navigation
import com.example.eim.model.domain.Post
import com.example.eim.model.domain.Reaction
import com.example.eim.model.domain.Shortcut
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PostRepository : JpaRepository<Post, Long> {
	fun findByUserId(userId: Long): List<Post>
}

@Repository
interface ReactionRepository : JpaRepository<Reaction, Long>

@Repository
interface ShortcutRepository : JpaRepository<Shortcut, Long> {
	fun findByUserId(userId: Long): List<Shortcut>
}

@Repository
interface NavigationRepository : JpaRepository<Navigation, Long>

@Repository
interface AppRepository : JpaRepository<App, Long>

@Repository
interface LanguageLineRepository : JpaRepository<LanguageLine, Long>
