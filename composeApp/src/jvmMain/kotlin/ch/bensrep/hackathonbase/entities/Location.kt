package ch.bensrep.hackathonbase.entities

import kotlinx.serialization.Serializable

@Serializable
data class Location(
    val Icon: String,
    val Name: String,
    val Coordinates: Coordinates
)
