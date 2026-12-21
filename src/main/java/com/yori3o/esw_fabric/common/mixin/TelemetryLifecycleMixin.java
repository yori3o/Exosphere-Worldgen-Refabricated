package com.yori3o.esw_fabric.common.mixin;

import com.yori3o.esw_fabric.telemetry.TelemetryClient;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
abstract class TelemetryLifecycleMixin {
    @Inject(method = "tick()V", at = @At("HEAD"))
    private void esw_fabric$trackWorld(CallbackInfo ci) {
        TelemetryClient.tick();
    }

    @Inject(method = "close()V", at = @At("HEAD"))
    private void esw_fabric$finishSession(CallbackInfo ci) {
        TelemetryClient.close();
    }
}
