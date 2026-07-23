package io.github.rosinarasto.weartracker.service

import io.github.rosinarasto.weartracker.jpa.entity.ComponentEntity

/**
 * Service interface for managing [ComponentEntity].
 */
interface ComponentService {

    /**
     *  Retrieves all components associated with a specific gear ID.
     *  @param gearId The ID of the gear for which to retrieve components.
     *
     *  @return A list of [ComponentEntity] objects associated with the given gear ID.
     */
    fun getAllComponentsByGearId(gearId: Long): List<ComponentEntity>
}