package ru.kochkaev.zixamc.democraty

import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint
import ru.kochkaev.zixamc.api.config.ConfigManager

object ZixaMCDemocratyPreLaunch: PreLaunchEntrypoint {
    override fun onPreLaunch() {
        ConfigManager.registerConfig(Config)
    }
}
