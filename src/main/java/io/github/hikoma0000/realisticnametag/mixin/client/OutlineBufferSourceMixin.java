package io.github.hikoma0000.realisticnametag.mixin.client;

//? if >=26.3 {
/*import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.feature.TextFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TextFeatureRenderer.class)
public class OutlineBufferSourceMixin {
    @Redirect(
            method = "buildGroup",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/feature/TextFeatureRenderer$Submit;displayMode()Lnet/minecraft/client/gui/Font$DisplayMode;")
    )
    private Font.DisplayMode markNameTag(TextFeatureRenderer.Submit submit) {
        DelayedNametagRenderer.isFlushing = DelayedNametagRenderer.NAME_TAGS.remove(submit);
        return submit.displayMode();
    }

    @Inject(method = "buildGroup", at = @At("RETURN"))
    private void unmarkNameTag(CallbackInfo ci) {
        DelayedNametagRenderer.isFlushing = false;
    }
}
*///?} elif >=26.2 {
/*import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(LevelRenderer.class)
public class OutlineBufferSourceMixin {
}
*///?} else {
import net.minecraft.client.renderer.OutlineBufferSource;
import org.spongepowered.asm.mixin.Mixin;
//? if fabric && >=1.21.9 {
/*import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
*///?}

@Mixin(OutlineBufferSource.class)
public class OutlineBufferSourceMixin {
    //? if fabric && >=1.21.9 {
    /*@Inject(method = "endOutlineBatch", at = @At("TAIL"))
    private void flushNametagsAfterEntities(CallbackInfo ci) {
        DelayedNametagRenderer.INSTANCE.flush();
    }
    *///?}
}
//?}
