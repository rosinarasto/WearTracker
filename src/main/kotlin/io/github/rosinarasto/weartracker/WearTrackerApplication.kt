package io.github.rosinarasto.weartracker

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class WearTrackerApplication

fun main(args: Array<String>) {
    runApplication<WearTrackerApplication>(*args)
}
