package ch.bensrep.hackathonbase.entities

import kotlinx.serialization.Serializable

@Serializable
data class Coordinates(
    val X: Double,
    val Y: Double
)
