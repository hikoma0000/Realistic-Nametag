package io.github.hikoma0000.realisticnametag.neoforge;

//? if neoforge && <26.2 {
import io.github.hikoma0000.realisticnametag.RealisticNametag;
import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

@EventBusSubscriber(modid = RealisticNametag.MOD_ID, value = Dist.CLIENT)
public class NeoForgeClientEvents {

    //? if >=26.1 {
    /*@SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent.AfterTranslucentFeatures event) {
        DelayedNametagRenderer.INSTANCE.flush();
    }
    *///?} elif >=1.21.6 {
    /*@SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent.AfterEntities event) {
        DelayedNametagRenderer.INSTANCE.flush();
    }
    *///?} else {
    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_ENTITIES) {
            DelayedNametagRenderer.INSTANCE.flush();
        }
    }
    //?}
}
//?}
