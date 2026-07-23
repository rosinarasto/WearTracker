package io.github.rosinarasto.weartracker.rest.controller

import io.github.rosinarasto.weartracker.rest.RestConstants
import io.github.rosinarasto.weartracker.rest.dto.ComponentDto
import io.github.rosinarasto.weartracker.service.ComponentService
import io.github.rosinarasto.weartracker.service.mapper.ComponentMapper
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(RestConstants.COMPONENTS_PATH)
@Tag(name = "Component", description = "Operations for tracked components")
class ComponentController(
    private val componentMapper: ComponentMapper,
    private val componentService: ComponentService
) {

    /**
     * Retrieves all components for a given gearId.
     *
     * @return A list of all [ComponentDto] for the specified gearId.
     */
    @GetMapping(RestConstants.GEAR_ID_PATH)
    @Operation(summary = "Returns all components for given gearId")
    fun getAllComponentsByGearId(@PathVariable("gearId") gearId: Long): List<ComponentDto> {
        return componentService.getAllComponentsByGearId(gearId).map(componentMapper::toDto)
    }
}