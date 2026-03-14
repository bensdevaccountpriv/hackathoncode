package ch.bensrep.hackathonbase.repository

import ch.bensrep.hackathonbase.entities.Dumpable
import kotlinx.serialization.json.Json
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString
import java.io.File

class Exporter (private val file: File){
    private val json = Json {
        prettyPrint = true
        ignoreUnknownKeys = true
    }

    fun export(data: Dumpable) {
        val jsonString = json.encodeToString(data)
        file.writeText(jsonString)
    }
    fun deleteDatabaseFile(file: File) {
        if (file.exists()) {
            val deleted = file.delete()
            if (deleted) {
                println("File deleted successfully. Data reset.")
            } else {
                println("Failed to delete the file.")
            }
        } else {
            println("No file found to delete.")
        }
    }
}