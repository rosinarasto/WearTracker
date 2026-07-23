package io.github.rosinarasto.weartracker.jpa.repository

import io.github.rosinarasto.weartracker.jpa.entity.GearEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

/**
 * Repository interface for managing [GearEntity] objects in the database.
 */
@Repository
interface GearRepository : JpaRepository<GearEntity, Long>
