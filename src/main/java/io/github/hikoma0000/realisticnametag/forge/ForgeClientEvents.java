package io.github.hikoma0000.realisticnametag.forge;

//? if forge && >=1.20 {
/*import io.github.hikoma0000.realisticnametag.RealisticNametag;
import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = RealisticNametag.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ForgeClientEvents {

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_ENTITIES) {
            DelayedNametagRenderer.INSTANCE.flush();
        }
    }
}
*///?}
