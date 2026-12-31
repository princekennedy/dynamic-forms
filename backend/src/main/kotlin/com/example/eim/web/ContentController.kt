package com.example.eim.web

import com.example.eim.model.domain.App
import com.example.eim.model.domain.LanguageLine
import com.example.eim.model.domain.Navigation
import com.example.eim.model.domain.Post
import com.example.eim.model.domain.Reaction
import com.example.eim.model.domain.Shortcut
import com.example.eim.service.AppService
import com.example.eim.service.LanguageLineService
import com.example.eim.service.NavigationService
import com.example.eim.service.PostService
import com.example.eim.service.ReactionService
import com.example.eim.service.ShortcutService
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

/** Content, social and navigation endpoints. */
@RestController
@RequestMapping("/api")
class ContentController(
	private val posts: PostService,
	private val reactions: ReactionService,
	private val shortcuts: ShortcutService,
	private val navigations: NavigationService,
	private val apps: AppService,
	private val languageLines: LanguageLineService,
) {

	// --- posts ---
	@GetMapping("/posts") fun allPosts() = posts.all()
	@GetMapping("/posts/{id}") fun post(@PathVariable id: Long) = posts.get(id)
	@PostMapping("/posts") @ResponseStatus(HttpStatus.CREATED) fun createPost(@RequestBody e: Post) = posts.create(e)
	@PutMapping("/posts/{id}") fun updatePost(@PathVariable id: Long, @RequestBody e: Post) = posts.update(id, e)
	@DeleteMapping("/posts/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deletePost(@PathVariable id: Long) = posts.delete(id)

	// --- reactions ---
	@GetMapping("/reactions") fun allReactions() = reactions.all()
	@GetMapping("/reactions/{id}") fun reaction(@PathVariable id: Long) = reactions.get(id)
	@PostMapping("/reactions") @ResponseStatus(HttpStatus.CREATED) fun createReaction(@RequestBody e: Reaction) = reactions.create(e)
	@PutMapping("/reactions/{id}") fun updateReaction(@PathVariable id: Long, @RequestBody e: Reaction) = reactions.update(id, e)
	@DeleteMapping("/reactions/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteReaction(@PathVariable id: Long) = reactions.delete(id)

	// --- shortcuts ---
	@GetMapping("/shortcuts") fun allShortcuts() = shortcuts.all()
	@GetMapping("/shortcuts/{id}") fun shortcut(@PathVariable id: Long) = shortcuts.get(id)
	@PostMapping("/shortcuts") @ResponseStatus(HttpStatus.CREATED) fun createShortcut(@RequestBody e: Shortcut) = shortcuts.create(e)
	@PutMapping("/shortcuts/{id}") fun updateShortcut(@PathVariable id: Long, @RequestBody e: Shortcut) = shortcuts.update(id, e)
	@DeleteMapping("/shortcuts/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteShortcut(@PathVariable id: Long) = shortcuts.delete(id)

	// --- navigation ---
	@GetMapping("/navigations") fun allNavigations() = navigations.all()
	@GetMapping("/navigations/{id}") fun navigation(@PathVariable id: Long) = navigations.get(id)
	@PostMapping("/navigations") @ResponseStatus(HttpStatus.CREATED) fun createNavigation(@RequestBody e: Navigation) = navigations.create(e)
	@PutMapping("/navigations/{id}") fun updateNavigation(@PathVariable id: Long, @RequestBody e: Navigation) = navigations.update(id, e)
	@DeleteMapping("/navigations/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteNavigation(@PathVariable id: Long) = navigations.delete(id)

	// --- apps ---
	@GetMapping("/apps") fun allApps() = apps.all()
	@GetMapping("/apps/{id}") fun app(@PathVariable id: Long) = apps.get(id)
	@PostMapping("/apps") @ResponseStatus(HttpStatus.CREATED) fun createApp(@RequestBody e: App) = apps.create(e)
	@PutMapping("/apps/{id}") fun updateApp(@PathVariable id: Long, @RequestBody e: App) = apps.update(id, e)
	@DeleteMapping("/apps/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteApp(@PathVariable id: Long) = apps.delete(id)

	// --- language lines ---
	@GetMapping("/language-lines") fun allLanguageLines() = languageLines.all()
	@GetMapping("/language-lines/{id}") fun languageLine(@PathVariable id: Long) = languageLines.get(id)
	@PostMapping("/language-lines") @ResponseStatus(HttpStatus.CREATED) fun createLanguageLine(@RequestBody e: LanguageLine) = languageLines.create(e)
	@PutMapping("/language-lines/{id}") fun updateLanguageLine(@PathVariable id: Long, @RequestBody e: LanguageLine) = languageLines.update(id, e)
	@DeleteMapping("/language-lines/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteLanguageLine(@PathVariable id: Long) = languageLines.delete(id)
}
