package ch.bensrep.hackathonbase.repository

import ch.bensrep.hackathonbase.entities.Dumpable
import kotlinx.serialization.json.Json
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString
import java.io.File

class Importer(private val file: File) {
    private val json = Json {
        prettyPrint = true
        ignoreUnknownKeys = true
    }

    fun importData(): Dumpable? {
        return try {
            if (!file.exists()) return null
            val content = file.readText()
            json.decodeFromString<Dumpable>(content)
        } catch (e: Exception) {
            println("Error reading file: ${e.message}")
            null
        }
    }
}