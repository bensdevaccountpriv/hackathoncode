package ch.bensrep.hackathonbase.entities

import hackathonbase.composeapp.generated.resources.Res
import kotlinx.serialization.Serializable

@Serializable
data class Citizen(
    val Icon: String,
    val Firstname: String,
    val Lastname: String,
    val Home: Location,
    val Schdule: List<Schedule>,
)