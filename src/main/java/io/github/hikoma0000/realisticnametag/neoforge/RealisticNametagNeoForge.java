package io.github.hikoma0000.realisticnametag.neoforge;

//? if neoforge && >=1.20.5 {
import io.github.hikoma0000.realisticnametag.RealisticNametag;
import io.github.hikoma0000.realisticnametag.config.ServerConfig;
import io.github.hikoma0000.realisticnametag.mixin.network.ServerConfigurationPacketListenerImplAccessor;
import io.github.hikoma0000.realisticnametag.network.ModPresenceChecker;
import net.minecraft.network.protocol.configuration.ServerConfigurationPacketListener;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.network.event.RegisterConfigurationTasksEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@Mod(RealisticNametag.MOD_ID)
public class RealisticNametagNeoForge {

    public RealisticNametagNeoForge(ModContainer modContainer, IEventBus modEventBus) {
        modContainer.registerConfig(ModConfig.Type.SERVER, ServerConfig.SPEC, "realisticnametag-server.toml");
        modEventBus.register(this);
    }

    @SubscribeEvent
    public void onRegisterPayloadHandlers(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar(RealisticNametag.MOD_ID)
                .optional();

        registrar.commonToServer(
                ModPresenceChecker.TYPE,
                ModPresenceChecker.STREAM_CODEC,
                (payload, context) -> {
                }
        );
    }

    @SubscribeEvent
    public void onRegisterConfigurationTasks(final RegisterConfigurationTasksEvent event) {
        ServerConfigurationPacketListener listener = event.getListener();
        if (!listener.hasChannel(ModPresenceChecker.TYPE)) {
            String language = ((ServerConfigurationPacketListenerImplAccessor) listener).getClientInformation().language();
            listener.disconnect(RealisticNametag.missingOnClientMessage(language));
        }
    }
}
//?} elif neoforge {
/*import io.github.hikoma0000.realisticnametag.RealisticNametag;
import io.github.hikoma0000.realisticnametag.config.ServerConfig;
import io.github.hikoma0000.realisticnametag.network.ModPresenceChecker;
import net.minecraft.network.protocol.configuration.ServerConfigurationPacketListener;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.network.event.OnGameConfigurationEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlerEvent;

@Mod(RealisticNametag.MOD_ID)
public class RealisticNametagNeoForge {

    public RealisticNametagNeoForge(IEventBus modEventBus) {
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, ServerConfig.SPEC, "realisticnametag-server.toml");
        modEventBus.register(this);
    }

    @SubscribeEvent
    public void onRegisterPayloadHandler(final RegisterPayloadHandlerEvent event) {
        event.registrar(RealisticNametag.MOD_ID)
                .optional()
                .common(ModPresenceChecker.ID, ModPresenceChecker::read, (payload, context) -> {
                });
    }

    @SubscribeEvent
    public void onGameConfiguration(final OnGameConfigurationEvent event) {
        ServerConfigurationPacketListener listener = event.getListener();
        if (!listener.isConnected(ModPresenceChecker.ID)) {
            listener.disconnect(RealisticNametag.missingOnClientMessage(RealisticNametag.DEFAULT_LANGUAGE));
        }
    }
}
*///?}
