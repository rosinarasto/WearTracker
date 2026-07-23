package io.github.rosinarasto.weartracker.service

import io.github.rosinarasto.weartracker.jpa.entity.GearEntity

/**
 * Service interface for managing [GearEntity].
 */
interface GearService {

    /**
     *  Retrieves all gear entities from the database.
     *
     *  @return A list of all [GearEntity] objects.
     */
    fun getAllGears(): List<GearEntity>
}