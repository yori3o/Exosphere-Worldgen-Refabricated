package com.yori3o.esw_fabric.impl;

import java.nio.file.Path;

public final class PlatformUtil {
    public static Path getConfigDir() {
        //? if fabric {
        return net.fabricmc.loader.api.FabricLoader.getInstance().getConfigDir();
        //? } else {
        /*return net.neoforged.fml.loading.FMLPaths.CONFIGDIR.get();
        *///? }
    }

    public static boolean isFabric() {
        //? if fabric {
        return true;
        //? } else {
        /*return false;
        *///? }
    }
}
