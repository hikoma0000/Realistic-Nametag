package io.github.hikoma0000.realisticnametag.mixin.client;

//? if >=26.3 {
/*import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import io.github.hikoma0000.realisticnametag.client.compat.IrisCompat;
import io.github.hikoma0000.realisticnametag.config.NametagSettings;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.feature.phase.TranslucentFeatureRenderPhase;
import net.minecraft.client.renderer.feature.submit.TranslucentSubmit;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(SubmitNodeCollection.class)
public abstract class EntityRendererMixin {
    @Redirect(
            method = "submitNameTag",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/feature/phase/TranslucentFeatureRenderPhase;submit(Lnet/minecraft/client/renderer/feature/submit/TranslucentSubmit;)V")
    )
    private void submitDepthTested(TranslucentFeatureRenderPhase seeThrough, TranslucentSubmit submit) {
        if (NametagSettings.shouldApply() && !IrisCompat.isShadowPass()) {
            DelayedNametagRenderer.NAME_TAGS.add(submit);
            ((SubmitNodeCollection) (Object) this).nameTags.submit(submit);
        } else {
            seeThrough.submit(submit);
        }
    }
}
*///?} elif >=26.2 {
/*import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import io.github.hikoma0000.realisticnametag.client.compat.IrisCompat;
import io.github.hikoma0000.realisticnametag.config.NametagSettings;
import net.minecraft.client.renderer.feature.NameTagFeatureRenderer;
import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderTypeFeatureRenderer.class)
public abstract class EntityRendererMixin {
    @Inject(method = "executeGroup", at = @At("HEAD"))
    private void enableNameTagDepthTest(CallbackInfo ci) {
        if ((Object) this instanceof NameTagFeatureRenderer && NametagSettings.shouldApply() && !IrisCompat.isShadowPass()) {
            DelayedNametagRenderer.isFlushing = true;
        }
    }

    @Inject(method = "executeGroup", at = @At("RETURN"))
    private void disableNameTagDepthTest(CallbackInfo ci) {
        DelayedNametagRenderer.isFlushing = false;
    }
}
*///?} else {
import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import io.github.hikoma0000.realisticnametag.client.compat.IrisCompat;
import io.github.hikoma0000.realisticnametag.config.NametagSettings;
import net.minecraft.client.renderer.MultiBufferSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
//? if >=1.21.9 {
/*import net.minecraft.client.renderer.feature.NameTagFeatureRenderer;
*///?} else {
import net.minecraft.client.renderer.entity.EntityRenderer;
//?}

//? if >=1.21.9 {
/*@Mixin(NameTagFeatureRenderer.class)
*///?} else {
@Mixin(EntityRenderer.class)
//?}
public abstract class EntityRendererMixin {
    //? if >=26.1 {
    /*private static final String RENDER_NAME_TAG = "renderTranslucent";
    *///?} elif >=1.21.9 {
    /*private static final String RENDER_NAME_TAG = "render";
    *///?} elif >=1.21.2 {
    /*private static final String RENDER_NAME_TAG = "renderNameTag(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lnet/minecraft/network/chat/Component;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V";
    *///?} elif >=1.20.5 {
    private static final String RENDER_NAME_TAG = "renderNameTag(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/network/chat/Component;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IF)V";
    //?} else {
    /*private static final String RENDER_NAME_TAG = "renderNameTag(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/network/chat/Component;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V";
    *///?}

    @ModifyVariable(
            method = RENDER_NAME_TAG,
            at = @At("HEAD"),
            argsOnly = true
    )
    //? if >=1.21.9 {
    /*private MultiBufferSource.BufferSource modifyBufferSource(MultiBufferSource.BufferSource original) {
        if (NametagSettings.shouldApply() && !IrisCompat.isShadowPass()) {
            return DelayedNametagRenderer.INSTANCE.bufferSource();
        }
        return original;
    }
    *///?} else {
    private MultiBufferSource modifyBufferSource(MultiBufferSource original) {
        if (NametagSettings.shouldApply() && !IrisCompat.isShadowPass()) {
            return DelayedNametagRenderer.INSTANCE;
        }
        return original;
    }
    //?}
}
//?}
