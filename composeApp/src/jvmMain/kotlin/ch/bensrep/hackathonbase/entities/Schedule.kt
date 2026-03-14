package ch.bensrep.hackathonbase.entities

import kotlinx.serialization.Serializable
import java.time.LocalTime

@Serializable
data class Schedule(
    val Activity: String,
    val Location: Location,
    val Time: String,
){
    val registerTime: LocalTime
        get() = LocalTime.parse(Time)
}
