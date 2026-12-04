package io.github.hikoma0000.realisticnametag.client;

//? if >=26.3 {
/*import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import io.github.hikoma0000.realisticnametag.RealisticNametag;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.oit.OitPipelineSet;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.resources.Identifier;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public class DelayedNametagRenderer {
    public static final Set<Object> NAME_TAGS = Collections.newSetFromMap(new WeakHashMap<>());
    public static boolean isFlushing = false;

    private static final String SEE_THROUGH = "IS_SEE_THROUGH";
    private static final String GRAYSCALE = "IS_GRAYSCALE";
    private static final String TEXT = "text_see_through";
    private static final String TEXT_GRAYSCALE = "text_grayscale_see_through";
    private static final DepthStencilState DEPTH_TEST = new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false);

    private static final Map<RenderPipeline, RenderPipeline> PIPELINES = Map.of(
            RenderPipelines.TEXT_SEE_THROUGH, RenderPipeline.builder(RenderPipelines.TEXT_SNIPPET)
                    .withLocation(Identifier.fromNamespaceAndPath(RealisticNametag.MOD_ID, "pipeline/" + TEXT))
                    .withShaderDefine(SEE_THROUGH)
                    .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
                    .withDepthStencilState(DEPTH_TEST)
                    .build(),
            RenderPipelines.TEXT_GRAYSCALE_SEE_THROUGH, RenderPipeline.builder(RenderPipelines.TEXT_SNIPPET)
                    .withLocation(Identifier.fromNamespaceAndPath(RealisticNametag.MOD_ID, "pipeline/" + TEXT_GRAYSCALE))
                    .withShaderDefine(GRAYSCALE)
                    .withShaderDefine(SEE_THROUGH)
                    .withColorTargetState(ColorTargetState.DEFAULT)
                    .withDepthStencilState(DEPTH_TEST)
                    .build()
    );
    private static final Map<RenderPipeline, OitPipelineSet> OIT_PIPELINES = Map.of(
            RenderPipelines.TEXT_SEE_THROUGH, OitPipelineSet.builder(RealisticNametag.MOD_ID + "_" + TEXT,
                    RenderPipeline.builder(RenderPipelines.TEXT_SNIPPET).withShaderDefine(SEE_THROUGH)).build(),
            RenderPipelines.TEXT_GRAYSCALE_SEE_THROUGH, OitPipelineSet.builder(RealisticNametag.MOD_ID + "_" + TEXT_GRAYSCALE,
                    RenderPipeline.builder(RenderPipelines.TEXT_SNIPPET).withShaderDefine(GRAYSCALE).withShaderDefine(SEE_THROUGH)).build()
    );

    private DelayedNametagRenderer() {
    }

    public static PreparedRenderType depthTested(PreparedRenderType type) {
        RenderPipeline pipeline = PIPELINES.get(type.pipeline());
        if (pipeline == null) {
            return type;
        }
        return new PreparedRenderType(type.name(), pipeline, OIT_PIPELINES.get(type.pipeline()),
                type.dynamicTransforms(), type.scissorState(), type.textures());
    }
}
*///?} elif >=26.2 {
/*public class DelayedNametagRenderer {
    public static boolean isFlushing = false;

    private DelayedNametagRenderer() {
    }
}
*///?} else {
//? if <1.21.5 {
import com.mojang.blaze3d.systems.RenderSystem;
//?}
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.hikoma0000.realisticnametag.client.compat.VoiceChatCompat;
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

    //? if >=1.21.9 {
    /*private final SequencedMap<RenderType, ByteBufferBuilder> fixedBuffers = new LinkedHashMap<>();
    private final MultiBufferSource.BufferSource bufferSource =
            new MultiBufferSource.BufferSource(new ByteBufferBuilder(SHARED_BUFFER_SIZE), fixedBuffers) {
                @Override
                public VertexConsumer getBuffer(RenderType renderType) {
                    fixedBuffers.computeIfAbsent(renderType, rt -> new ByteBufferBuilder(FIXED_BUFFER_SIZE));
                    return super.getBuffer(renderType);
                }
            };
    *///?} elif >=1.21 {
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

    //? if >=1.21.9 {
    /*public MultiBufferSource.BufferSource bufferSource() {
        return bufferSource;
    }

    *///?}
    @Override
    public VertexConsumer getBuffer(RenderType renderType) {
        //? if >=1.21 && <1.21.9 {
        fixedBuffers.computeIfAbsent(renderType, rt -> new ByteBufferBuilder(FIXED_BUFFER_SIZE));
        //?} elif <1.21 {
        /*fixedBuffers.computeIfAbsent(renderType, rt -> new BufferBuilder(FIXED_BUFFER_SIZE));
        *///?}
        return bufferSource.getBuffer(renderType);
    }

    public void flush() {
        isFlushing = true;
        //? if <1.21.5 {
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(515);
        //?}

        List<RenderType> types = new ArrayList<>(fixedBuffers.keySet());
        types.sort(VoiceChatCompat.ICONS_LAST);

        for (RenderType renderType : types) {
            bufferSource.endBatch(renderType);
        }
        bufferSource.endLastBatch();
        isFlushing = false;
    }
}
//?}
