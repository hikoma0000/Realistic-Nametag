package io.github.hikoma0000.realisticnametag.mixin.client;

import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
//? if forge && <1.20 {
/*import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
*///?}

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {
    //? if forge && <1.20 {
    /*@Inject(
            method = "renderLevel",
            at = @At(value = "INVOKE_STRING", target = "Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V", args = "ldc=blockentities")
    )
    private void flushNametagsAfterEntities(CallbackInfo ci) {
        DelayedNametagRenderer.INSTANCE.flush();
    }
    *///?}
}
