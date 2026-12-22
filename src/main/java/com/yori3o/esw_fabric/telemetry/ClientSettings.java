//? if neoforge {
/*package com.yori3o.esw_fabric.telemetry;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(value = "esw_fabric", dist = Dist.CLIENT)
public final class ClientSettings {
    public ClientSettings(ModContainer container) {
        if (net.neoforged.fml.ModList.get().isLoaded("yet_another_config_lib_v3")) {
            container.registerExtensionPoint(net.neoforged.neoforge.client.gui.IConfigScreenFactory.class,
                (mod, parent) -> com.yori3o.esw_fabric.telemetry.TelemetryOptions.create(parent));
        }
    }
}
*///? }
