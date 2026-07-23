package io.github.rosinarasto.weartracker.jpa.entity

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table

@Entity
@Table(name = "gear")
open class GearEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var name: String = "",

    @OneToMany(mappedBy = "gear", cascade = [CascadeType.ALL], orphanRemoval = true)
    var components: MutableList<ComponentEntity> = mutableListOf()
)
