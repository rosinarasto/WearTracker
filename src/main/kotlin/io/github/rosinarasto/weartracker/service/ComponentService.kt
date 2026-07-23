package io.github.rosinarasto.weartracker.service

import io.github.rosinarasto.weartracker.jpa.entity.ComponentEntity
import io.github.rosinarasto.weartracker.jpa.entity.GearEntity

/**
 * Service interface for managing [ComponentEntity].
 */
interface ComponentService {

    fun getAllComponentsByGear(gear: GearEntity): List<ComponentEntity>
}