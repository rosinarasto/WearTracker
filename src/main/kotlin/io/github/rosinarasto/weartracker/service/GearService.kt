package io.github.rosinarasto.weartracker.service

import io.github.rosinarasto.weartracker.jpa.entity.GearEntity

/**
 * Service interface for managing [GearEntity].
 */
interface GearService {

    fun getAllGears(): List<GearEntity>
}