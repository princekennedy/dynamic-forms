package com.example.eim.web

import com.example.eim.service.BranchService
import com.example.eim.service.CityService
import com.example.eim.service.CountryService
import com.example.eim.service.DepartmentService
import com.example.eim.service.PositionService
import com.example.eim.service.TenantRecordService
import com.example.eim.service.TownService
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

/** CRUD endpoints for the organizational hierarchy. */
@RestController
@RequestMapping("/api")
class OrgController(
	private val branches: BranchService,
	private val departments: DepartmentService,
	private val positions: PositionService,
	private val cities: CityService,
	private val countries: CountryService,
	private val towns: TownService,
	private val tenants: TenantRecordService,
) {

	// --- branches ---
	@GetMapping("/branches") fun allBranches() = branches.all()
	@GetMapping("/branches/{id}") fun branch(@PathVariable id: Long) = branches.get(id)
	@PostMapping("/branches") @ResponseStatus(HttpStatus.CREATED) fun createBranch(@RequestBody e: com.example.eim.model.domain.Branch) = branches.create(e)
	@PutMapping("/branches/{id}") fun updateBranch(@PathVariable id: Long, @RequestBody e: com.example.eim.model.domain.Branch) = branches.update(id, e)
	@DeleteMapping("/branches/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteBranch(@PathVariable id: Long) = branches.delete(id)

	// --- departments ---
	@GetMapping("/departments") fun allDepartments() = departments.all()
	@GetMapping("/departments/{id}") fun department(@PathVariable id: Long) = departments.get(id)
	@PostMapping("/departments") @ResponseStatus(HttpStatus.CREATED) fun createDepartment(@RequestBody e: com.example.eim.model.domain.Department) = departments.create(e)
	@PutMapping("/departments/{id}") fun updateDepartment(@PathVariable id: Long, @RequestBody e: com.example.eim.model.domain.Department) = departments.update(id, e)
	@DeleteMapping("/departments/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteDepartment(@PathVariable id: Long) = departments.delete(id)

	// --- positions ---
	@GetMapping("/positions") fun allPositions() = positions.all()
	@GetMapping("/positions/{id}") fun position(@PathVariable id: Long) = positions.get(id)
	@PostMapping("/positions") @ResponseStatus(HttpStatus.CREATED) fun createPosition(@RequestBody e: com.example.eim.model.domain.Position) = positions.create(e)
	@PutMapping("/positions/{id}") fun updatePosition(@PathVariable id: Long, @RequestBody e: com.example.eim.model.domain.Position) = positions.update(id, e)
	@DeleteMapping("/positions/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deletePosition(@PathVariable id: Long) = positions.delete(id)

	// --- cities ---
	@GetMapping("/cities") fun allCities() = cities.all()
	@GetMapping("/cities/{id}") fun city(@PathVariable id: Long) = cities.get(id)
	@PostMapping("/cities") @ResponseStatus(HttpStatus.CREATED) fun createCity(@RequestBody e: com.example.eim.model.domain.City) = cities.create(e)
	@PutMapping("/cities/{id}") fun updateCity(@PathVariable id: Long, @RequestBody e: com.example.eim.model.domain.City) = cities.update(id, e)
	@DeleteMapping("/cities/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteCity(@PathVariable id: Long) = cities.delete(id)

	// --- countries ---
	@GetMapping("/countries") fun allCountries() = countries.all()
	@GetMapping("/countries/{id}") fun country(@PathVariable id: Long) = countries.get(id)
	@PostMapping("/countries") @ResponseStatus(HttpStatus.CREATED) fun createCountry(@RequestBody e: com.example.eim.model.domain.Country) = countries.create(e)
	@PutMapping("/countries/{id}") fun updateCountry(@PathVariable id: Long, @RequestBody e: com.example.eim.model.domain.Country) = countries.update(id, e)
	@DeleteMapping("/countries/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteCountry(@PathVariable id: Long) = countries.delete(id)

	// --- towns ---
	@GetMapping("/towns") fun allTowns() = towns.all()
	@GetMapping("/towns/{id}") fun town(@PathVariable id: Long) = towns.get(id)
	@PostMapping("/towns") @ResponseStatus(HttpStatus.CREATED) fun createTown(@RequestBody e: com.example.eim.model.domain.Town) = towns.create(e)
	@PutMapping("/towns/{id}") fun updateTown(@PathVariable id: Long, @RequestBody e: com.example.eim.model.domain.Town) = towns.update(id, e)
	@DeleteMapping("/towns/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteTown(@PathVariable id: Long) = towns.delete(id)

	// --- tenant records (ops schema) ---
	@GetMapping("/tenant-records") fun allTenantRecords() = tenants.all()
	@GetMapping("/tenant-records/{id}") fun tenantRecord(@PathVariable id: Long) = tenants.get(id)
	@PostMapping("/tenant-records") @ResponseStatus(HttpStatus.CREATED) fun createTenantRecord(@RequestBody e: com.example.eim.model.domain.Tenant) = tenants.create(e)
	@PutMapping("/tenant-records/{id}") fun updateTenantRecord(@PathVariable id: Long, @RequestBody e: com.example.eim.model.domain.Tenant) = tenants.update(id, e)
	@DeleteMapping("/tenant-records/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun deleteTenantRecord(@PathVariable id: Long) = tenants.delete(id)
}
