package io.github.hikoma0000.realisticnametag.mixin.client.compat;

import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import io.github.hikoma0000.realisticnametag.config.NametagSettings;
import net.minecraft.client.renderer.MultiBufferSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Pseudo
@Mixin(targets = "de.maxhenkel.voicechat.voice.client.RenderEvents", remap = false)
public class VoiceChatCompatMixin {
    @ModifyVariable(
            method = "onRenderName",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0
    )
    private MultiBufferSource modifyVoiceChatBufferSource(MultiBufferSource originalBuffer) {
        if (NametagSettings.shouldApply()) {
            return DelayedNametagRenderer.INSTANCE;
        }
        return originalBuffer;
    }
}
