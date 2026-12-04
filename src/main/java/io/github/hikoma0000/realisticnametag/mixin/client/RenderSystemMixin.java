package io.github.hikoma0000.realisticnametag.mixin.client;

//? if >=26.3 {
/*import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RenderType.class)
public class RenderSystemMixin {
    @Inject(method = "prepare", at = @At("RETURN"), cancellable = true)
    private void useDepthTestedPipeline(CallbackInfoReturnable<PreparedRenderType> cir) {
        if (DelayedNametagRenderer.isFlushing) {
            cir.setReturnValue(DelayedNametagRenderer.depthTested(cir.getReturnValue()));
        }
    }
}
*///?} else {
import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//? if >=1.21.5 {
/*import com.mojang.blaze3d.opengl.GlStateManager;
*///?} else {
import com.mojang.blaze3d.systems.RenderSystem;
//?}

//? if >=1.21.5 {
/*@Mixin(value = GlStateManager.class, remap = false)
*///?} elif forge && <1.20 {
/*@Mixin(RenderSystem.class)
*///?} else {
@Mixin(value = RenderSystem.class, remap = false)
//?}
public class RenderSystemMixin {
    //? if >=26.2 {
    /*private static final int DEPTH_FUNC = 518;
    *///?} elif >=1.21.5 {
    /*private static final int DEPTH_FUNC = 515;
    *///?}

    //? if >=1.21.5 {
    /*@Inject(method = "_disableDepthTest", at = @At("HEAD"), cancellable = true)
    private static void onDisableDepthTest(CallbackInfo ci) {
        if (DelayedNametagRenderer.isFlushing) {
            GlStateManager._enableDepthTest();
            GlStateManager._depthFunc(DEPTH_FUNC);
            ci.cancel();
        }
    }
    *///?} else {

    @Inject(method = "disableDepthTest", at = @At("HEAD"), cancellable = true)
    private static void onDisableDepthTest(CallbackInfo ci) {
        if (DelayedNametagRenderer.isFlushing) {
            ci.cancel();
        }
    }
    //?}
}
//?}
