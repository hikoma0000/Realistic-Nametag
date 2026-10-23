package io.github.hikoma0000.realisticnametag.neoforge;

//? if neoforge {
import io.github.hikoma0000.realisticnametag.RealisticNametag;
import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

@EventBusSubscriber(modid = RealisticNametag.MOD_ID, value = Dist.CLIENT)
public class NeoForgeClientEvents {

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS) {
            DelayedNametagRenderer.INSTANCE.flush();
        }
    }
}
//?}
