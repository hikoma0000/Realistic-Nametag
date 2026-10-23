package io.github.hikoma0000.realisticnametag.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import io.github.hikoma0000.realisticnametag.config.NametagSettings;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import net.minecraft.network.chat.Component;
import org.joml.Matrix4f;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.RenderType;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin<T extends Entity> {
    //? if >=1.21 {
    private static final String RENDER_NAME_TAG = "renderNameTag(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/network/chat/Component;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IF)V";
    //?} else {
    /*private static final String RENDER_NAME_TAG = "renderNameTag(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/network/chat/Component;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V";
    *///?}

    @ModifyVariable(
            method = RENDER_NAME_TAG,
            at = @At("HEAD"),
            argsOnly = true
    )
    private MultiBufferSource modifyBufferSource(MultiBufferSource original) {
        if (NametagSettings.shouldApply()) {
            return DelayedNametagRenderer.INSTANCE;
        }
        return original;
    }


    @WrapOperation(
            method = RENDER_NAME_TAG,
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/Font;drawInBatch(Lnet/minecraft/network/chat/Component;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/gui/Font$DisplayMode;II)I",
                    ordinal = 0
            )
    )
    private int redirectFirstDrawInBatch(Font font, Component text, float x, float y, int color, boolean dropShadow, Matrix4f pose, MultiBufferSource bufferSource, Font.DisplayMode displayMode, int backgroundColor, int packedLightCoords, Operation<Integer> original) {
        if (NametagSettings.shouldApply()) {
            if (backgroundColor != 0) {
                VertexConsumer vertexConsumer = DelayedNametagRenderer.INSTANCE.getBuffer(RenderType.textBackground());
                float x1 = x - 1;
                float x2 = x + font.width(text) + 1;
                float y1 = y - 1;
                float y2 = y + 8 + 1;
                float z = -0.01F;

                int alpha = (backgroundColor >> 24) & 0xFF;
                realisticnametag$backgroundVertex(vertexConsumer, pose, x1, y1, z, alpha, packedLightCoords);
                realisticnametag$backgroundVertex(vertexConsumer, pose, x1, y2, z, alpha, packedLightCoords);
                realisticnametag$backgroundVertex(vertexConsumer, pose, x2, y2, z, alpha, packedLightCoords);
                realisticnametag$backgroundVertex(vertexConsumer, pose, x2, y1, z, alpha, packedLightCoords);
            }
            return original.call(font, text, x, y, -1, false, pose, DelayedNametagRenderer.INSTANCE, Font.DisplayMode.NORMAL, 0, packedLightCoords);
        }
        return original.call(font, text, x, y, color, dropShadow, pose, bufferSource, displayMode, backgroundColor, packedLightCoords);
    }

    @WrapOperation(
            method = RENDER_NAME_TAG,
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/Font;drawInBatch(Lnet/minecraft/network/chat/Component;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/gui/Font$DisplayMode;II)I",
                    ordinal = 1
            )
    )
    private int wrapSecondDrawInBatch(Font font, Component text, float x, float y, int color, boolean dropShadow, Matrix4f pose, MultiBufferSource bufferSource, Font.DisplayMode displayMode, int backgroundColor, int packedLightCoords, Operation<Integer> original) {
        if (NametagSettings.shouldApply()) {
            return 0;
        }
        return original.call(font, text, x, y, color, dropShadow, pose, bufferSource, displayMode, backgroundColor, packedLightCoords);
    }

    @Unique
    private static void realisticnametag$backgroundVertex(VertexConsumer consumer, Matrix4f pose, float x, float y, float z, int alpha, int light) {
        //? if >=1.21 {
        consumer.addVertex(pose, x, y, z).setColor(0, 0, 0, alpha).setLight(light);
        //?} else {
        /*consumer.vertex(pose, x, y, z).color(0, 0, 0, alpha).uv2(light).endVertex();
        *///?}
    }
}
