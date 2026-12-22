//? if fabric {
package com.yori3o.esw_fabric.telemetry;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.loader.api.FabricLoader;

public final class ModMenuIntegration implements ModMenuApi {
    @Override public ConfigScreenFactory<?> getModConfigScreenFactory() {
        if (!FabricLoader.getInstance().isModLoaded("yet_another_config_lib_v3")) {
            return ModMenuApi.super.getModConfigScreenFactory();
        }
        return TelemetryOptions::create;
    }
}
//? }
