package io.github.rosinarasto.weartracker.jpa.entity

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.OneToMany
import jakarta.persistence.Table

@Entity
@Table(name = "gear")
class GearEntity(

    @Column(nullable = false)
    var name: String = "",

    @OneToMany(mappedBy = "gear", cascade = [CascadeType.ALL], orphanRemoval = true)
    var components: MutableList<ComponentEntity> = mutableListOf()
) : BaseEntity()
