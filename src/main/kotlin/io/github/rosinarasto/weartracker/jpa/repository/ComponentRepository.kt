package io.github.rosinarasto.weartracker.jpa.repository

import io.github.rosinarasto.weartracker.jpa.entity.ComponentEntity
import io.github.rosinarasto.weartracker.jpa.entity.GearEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

/**
 * Repository for managing [ComponentEntity] objects in the database.
 */
@Repository
interface ComponentRepository : JpaRepository<ComponentEntity, Long> {

    /**
     * Finds all [ComponentEntity] objects associated with a specific [GearEntity] by its ID.
     * @param gearId The ID of the [GearEntity] for which to retrieve associated [ComponentEntity] objects.
     *
     * @return A list of [ComponentEntity] objects associated with the specified [GearEntity].
     */
    @Query(
        """
            select c
            from ComponentEntity c
            where c.gear.id = :gearId
            """)
    fun findAllByGearId(@Param("gearId") gearId: Long): List<ComponentEntity>
}
