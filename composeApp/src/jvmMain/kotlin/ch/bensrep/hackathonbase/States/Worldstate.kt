package ch.bensrep.hackathonbase.States

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import ch.bensrep.hackathonbase.entities.Dumpable

object Worldstate {
        var currentWorldData by mutableStateOf<Dumpable?>(null)
}