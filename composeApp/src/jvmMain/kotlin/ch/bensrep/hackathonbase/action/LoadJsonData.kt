package ch.bensrep.hackathonbase.action
import ch.bensrep.hackathonbase.States.Worldstate
import ch.bensrep.hackathonbase.entities.Dumpable
import ch.bensrep.hackathonbase.repository.Importer
import java.io.File

class LoadJsonData(val filename: String) {

    fun loadFile(): File? {
        val file = File(filename)
        return file.takeIf { it.exists() }
    }

    fun loadData(): Dumpable? {
        val file = loadFile()
        return file?.let { safeFile ->
            val importer = Importer(safeFile)
            val data = importer.importData()
            Worldstate.currentWorldData = data
            data
        }
    }
}