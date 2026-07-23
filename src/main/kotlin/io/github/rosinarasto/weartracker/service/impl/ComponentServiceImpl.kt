package io.github.rosinarasto.weartracker.service.impl

import io.github.rosinarasto.weartracker.jpa.entity.ComponentEntity
import io.github.rosinarasto.weartracker.jpa.entity.GearEntity
import io.github.rosinarasto.weartracker.jpa.repository.ComponentRepository
import io.github.rosinarasto.weartracker.service.ComponentService
import org.springframework.stereotype.Service

@Service
class ComponentServiceImpl(
    private val componentRepository: ComponentRepository
) : ComponentService {

    override fun getAllComponentsByGear(gear: GearEntity): List<ComponentEntity> {
        return componentRepository.findAllByGear(gear)
    }
}