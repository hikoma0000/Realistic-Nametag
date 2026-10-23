package io.github.hikoma0000.realisticnametag.client;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
//? if >=1.21 {
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import java.util.SequencedMap;
//?} else {
/*import com.mojang.blaze3d.vertex.BufferBuilder;
import java.util.Map;
*///?}

public class DelayedNametagRenderer implements MultiBufferSource {
    public static final DelayedNametagRenderer INSTANCE = new DelayedNametagRenderer();
    public static boolean isFlushing = false;

    private static final int SHARED_BUFFER_SIZE = 256;
    private static final int FIXED_BUFFER_SIZE = 1536;

    //? if >=1.21 {
    private final SequencedMap<RenderType, ByteBufferBuilder> fixedBuffers = new LinkedHashMap<>();
    private final MultiBufferSource.BufferSource bufferSource =
            MultiBufferSource.immediateWithBuffers(fixedBuffers, new ByteBufferBuilder(SHARED_BUFFER_SIZE));
    //?} else {
    /*private final Map<RenderType, BufferBuilder> fixedBuffers = new LinkedHashMap<>();
    private final MultiBufferSource.BufferSource bufferSource =
            MultiBufferSource.immediateWithBuffers(fixedBuffers, new BufferBuilder(SHARED_BUFFER_SIZE));
    *///?}

    private DelayedNametagRenderer() {
    }

    @Override
    public VertexConsumer getBuffer(RenderType renderType) {
        //? if >=1.21 {
        fixedBuffers.computeIfAbsent(renderType, rt -> new ByteBufferBuilder(FIXED_BUFFER_SIZE));
        //?} else {
        /*fixedBuffers.computeIfAbsent(renderType, rt -> new BufferBuilder(FIXED_BUFFER_SIZE));
        *///?}
        return bufferSource.getBuffer(renderType);
    }

    public void flush() {
        isFlushing = true;
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(515);

        RenderTarget translucentTarget = Minecraft.useShaderTransparency()
                ? Minecraft.getInstance().levelRenderer.getTranslucentTarget()
                : null;
        if (translucentTarget != null) {
            translucentTarget.bindWrite(false);
        }

        List<RenderType> types = new ArrayList<>(fixedBuffers.keySet());
        types.sort((t1, t2) -> {
            boolean isT1Intensity = t1.toString().contains("intensity");
            boolean isT2Intensity = t2.toString().contains("intensity");
            if (isT1Intensity && !isT2Intensity)
                return 1;
            if (!isT1Intensity && isT2Intensity)
                return -1;
            return t1.toString().compareTo(t2.toString());
        });

        for (RenderType renderType : types) {
            bufferSource.endBatch(renderType);
        }
        bufferSource.endLastBatch();

        if (translucentTarget != null) {
            Minecraft.getInstance().getMainRenderTarget().bindWrite(false);
        }
        isFlushing = false;
    }
}
