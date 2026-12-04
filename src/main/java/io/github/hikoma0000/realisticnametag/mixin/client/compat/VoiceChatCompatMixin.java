package io.github.hikoma0000.realisticnametag.mixin.client.compat;

import io.github.hikoma0000.realisticnametag.client.compat.IrisCompat;
import io.github.hikoma0000.realisticnametag.config.NametagSettings;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
//? if >=1.21.9 {
/*import net.minecraft.client.gui.Font;
import org.spongepowered.asm.mixin.injection.ModifyArg;
*///?} else {
import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
//?}
//? if >=1.21.9 && <1.21.11 {
/*import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.injection.Redirect;
*///?}

@Pseudo
@Mixin(targets = "de.maxhenkel.voicechat.voice.client.RenderEvents", remap = false)
public class VoiceChatCompatMixin {
    //? if >=1.21.9 {
    /*private static final String SUBMIT_TEXT = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitText(Lcom/mojang/blaze3d/vertex/PoseStack;FFLnet/minecraft/util/FormattedCharSequence;ZLnet/minecraft/client/gui/Font$DisplayMode;IIII)V";
    private static final int DISPLAY_MODE_INDEX = 5;

    @ModifyArg(
            method = "renderPlayerIcon",
            at = @At(value = "INVOKE", target = SUBMIT_TEXT, remap = true),
            index = DISPLAY_MODE_INDEX,
            require = 0
    )
    private Font.DisplayMode modifyVoiceChatDisplayMode(Font.DisplayMode original) {
        if (original == Font.DisplayMode.SEE_THROUGH && NametagSettings.shouldApply() && !IrisCompat.isShadowPass()) {
            return Font.DisplayMode.NORMAL;
        }
        return original;
    }
    *///?}
    //? if >=1.21.9 && <1.21.11 {
    /*private static final String TEXT_SEE_THROUGH = "Lnet/minecraft/client/renderer/RenderType;textSeeThrough(Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/client/renderer/RenderType;";

    @Redirect(
            method = "renderPlayerIcon",
            at = @At(value = "INVOKE", target = TEXT_SEE_THROUGH, remap = true),
            require = 0
    )
    private RenderType redirectVoiceChatSeeThrough(ResourceLocation location) {
        if (NametagSettings.shouldApply() && !IrisCompat.isShadowPass()) {
            return RenderType.text(location);
        }
        return RenderType.textSeeThrough(location);
    }
    *///?}
    //? if <1.21.9 {
    @ModifyVariable(
            method = "onRenderName",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0
    )
    private MultiBufferSource modifyVoiceChatBufferSource(MultiBufferSource originalBuffer) {
        if (NametagSettings.shouldApply() && !IrisCompat.isShadowPass()) {
            return DelayedNametagRenderer.INSTANCE;
        }
        return originalBuffer;
    }
    //?}
}
