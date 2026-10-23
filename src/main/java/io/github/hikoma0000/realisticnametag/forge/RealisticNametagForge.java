package io.github.hikoma0000.realisticnametag.forge;

//? if forge {
/*import io.github.hikoma0000.realisticnametag.RealisticNametag;
import io.github.hikoma0000.realisticnametag.config.ServerConfig;
import io.github.hikoma0000.realisticnametag.network.ModPresenceChecker;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@SuppressWarnings("removal")
@Mod(RealisticNametag.MOD_ID)
public class RealisticNametagForge {

    public RealisticNametagForge() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::init);
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, ServerConfig.SPEC, "realisticnametag-server.toml");
    }

    private void init(final FMLCommonSetupEvent event) {
        ModPresenceChecker.register();
    }
}
*///?}
