package com.yori3o.esw_fabric.telemetry;

import net.minecraft.client.gui.screens.Screen;

/** Client-only link. The library owns the settings and the session. */
public final class TelemetryOptions {
    private TelemetryOptions() {}

    public static Screen create(Screen parent) {
        try {
            Class<?> type = Class.forName("com.yori3o.telemetry.TelemetryScreen");
            return type.asSubclass(Screen.class).getConstructor(Screen.class).newInstance(parent);
        } catch (ReflectiveOperationException | LinkageError unavailable) {
            return parent;
        }
    }
}
