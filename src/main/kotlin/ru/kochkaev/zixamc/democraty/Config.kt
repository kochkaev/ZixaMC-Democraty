package ru.kochkaev.zixamc.democraty

import net.fabricmc.loader.api.FabricLoader
import ru.kochkaev.zixamc.api.config.ConfigFile
import java.io.File

data class Config (
    val petitionText: String = "",
    val referendumText: String = "",
    val contractText: String = "",
) {
    companion object: ConfigFile<Config>(
        file = File(FabricLoader.getInstance().configDir.toFile(), "ZixaMC-Democraty.json"),
        model = Config::class.java,
        supplier = ::Config,
    )
}