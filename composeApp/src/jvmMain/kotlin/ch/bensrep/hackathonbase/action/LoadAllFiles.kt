package ch.bensrep.hackathonbase.action

import java.io.File

class LoadAllFiles {
    private val databaseDir = File("database")

    fun getAllAvailableWorlds(): List<File> {
        // Return only files ending in .json, or an empty list if directory is missing
        return databaseDir.listFiles { file ->
            file.extension == "json"
        }?.toList() ?: emptyList()
    }
}