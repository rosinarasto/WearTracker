package io.github.rosinarasto.weartracker.service.mapper

import io.github.rosinarasto.weartracker.jpa.entity.ComponentEntity
import io.github.rosinarasto.weartracker.rest.dto.ComponentDto
import org.mapstruct.Mapper

/**
 * Mapper interface for mapping between [ComponentEntity] and [ComponentDto].
 */
@Mapper(componentModel = "spring")
interface ComponentMapper {

    /**
     * Maps a [ComponentEntity] to a [ComponentDto].
     * @param component The [ComponentEntity] to be mapped.
     *
     * @return The corresponding [ComponentDto].
     */
    fun toDto(component: ComponentEntity): ComponentDto
}