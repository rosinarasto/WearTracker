package io.github.rosinarasto.weartracker.service.mapper

import io.github.rosinarasto.weartracker.jpa.entity.GearEntity
import io.github.rosinarasto.weartracker.rest.dto.GearDto
import org.mapstruct.Mapper

/**
 * Mapper interface for converting between [GearEntity] and [GearDto].
 */
@Mapper(componentModel = "spring")
interface GearMapper {

    /**
     * Maps a [GearEntity] to a [GearDto].
     * @param gear the [GearEntity] to be mapped
     *
     * @return  the corresponding [GearDto]
     */
    fun toDto(gear: GearEntity): GearDto
}
