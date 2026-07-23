package io.github.rosinarasto.weartracker.rest.dto

/**
 * Data Transfer Object (DTO) representing a component.
 */
data class ComponentDto(
    val id: Long,
    val name: String,
    val gearId: Long
)
