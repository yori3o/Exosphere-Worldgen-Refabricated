//? if fabric {
package com.yori3o.esw_fabric.telemetry;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.loader.api.FabricLoader;

public final class ModMenuIntegration implements ModMenuApi {
    @Override public ConfigScreenFactory<?> getModConfigScreenFactory() {
        if (!FabricLoader.getInstance().isModLoaded("yo_telemetry")) {
            return ModMenuApi.super.getModConfigScreenFactory();
        }
        return TelemetryOptions::create;
    }
}
//? }
