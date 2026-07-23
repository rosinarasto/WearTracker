package io.github.rosinarasto.weartracker.service.impl

import io.github.rosinarasto.weartracker.jpa.entity.GearEntity
import io.github.rosinarasto.weartracker.jpa.repository.GearRepository
import io.github.rosinarasto.weartracker.service.GearService
import org.springframework.stereotype.Service

@Service
class GearServiceImpl(
    private val gearRepository: GearRepository
) : GearService {

    override fun getAllGears(): List<GearEntity> {
        return gearRepository.findAll()
    }
}