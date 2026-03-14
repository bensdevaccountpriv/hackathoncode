package ch.bensrep.hackathonbase.entities

import kotlinx.serialization.Serializable

@Serializable
data class Dumpable(
    val Locations: List<Location>,
    val Citizens: List<Citizen>
)
