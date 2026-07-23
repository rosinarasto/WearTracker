package io.github.rosinarasto.weartracker.rest.controller

import io.github.rosinarasto.weartracker.rest.RestConstants
import io.github.rosinarasto.weartracker.rest.dto.GearDto
import io.github.rosinarasto.weartracker.service.GearService
import io.github.rosinarasto.weartracker.service.mapper.GearMapper
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

/**
 * Controller for handling gear-related requests.
 */
@RestController
@RequestMapping(RestConstants.GEARS_PATH)
@Tag(name = "Gear", description = "Operations for tracked gear")
class GearController(
    private val gearMapper: GearMapper,
    private val gearService: GearService
) {

    /**
     * Retrieves all gears.
     *
     * @return A list of all [GearDto].
     */
    @GetMapping
    @Operation(summary = "List gear", description = "Returns all tracked gear.")
    fun getAllGears(): List<GearDto> {
        return gearService.getAllGears().map(gearMapper::toDto)
    }
}
