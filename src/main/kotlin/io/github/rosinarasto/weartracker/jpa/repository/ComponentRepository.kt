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

    @Query(
        """
            select c
            from ComponentEntity c
            where c.gear = :gear
            """)
    fun findAllByGear(@Param("gear") gear: GearEntity): List<ComponentEntity>
}
