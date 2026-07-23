package io.github.rosinarasto.weartracker.service.impl

import io.github.rosinarasto.weartracker.jpa.entity.ComponentEntity
import io.github.rosinarasto.weartracker.jpa.repository.ComponentRepository
import io.github.rosinarasto.weartracker.service.ComponentService
import org.springframework.stereotype.Service

@Service
class ComponentServiceImpl(
    private val componentRepository: ComponentRepository
) : ComponentService {

    override fun getAllComponentsByGearId(gearId: Long): List<ComponentEntity> {
        return componentRepository.findAllByGearId(gearId)
    }
}