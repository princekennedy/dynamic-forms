package com.example.eim.repo

import com.example.eim.model.domain.Branch
import com.example.eim.model.domain.City
import com.example.eim.model.domain.Country
import com.example.eim.model.domain.Department
import com.example.eim.model.domain.Position
import com.example.eim.model.domain.Town
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface BranchRepository : JpaRepository<Branch, Long>
@Repository
interface DepartmentRepository : JpaRepository<Department, Long>
@Repository
interface PositionRepository : JpaRepository<Position, Long>
@Repository
interface CityRepository : JpaRepository<City, Long>
@Repository
interface CountryRepository : JpaRepository<Country, Long>
@Repository
interface TownRepository : JpaRepository<Town, Long>
