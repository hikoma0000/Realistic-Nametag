package io.github.hikoma0000.realisticnametag.fabric;

//? if fabric && >=1.20.5 {
/*import io.github.hikoma0000.realisticnametag.RealisticNametag;
import io.github.hikoma0000.realisticnametag.mixin.network.ServerConfigurationPacketListenerImplAccessor;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerConfigurationConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerConfigurationNetworking;

public class RealisticNametagFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        PayloadTypeRegistry.configurationS2C().register(SettingsPayload.TYPE, SettingsPayload.STREAM_CODEC);

        ServerLifecycleEvents.SERVER_STARTING.register(FabricServerConfig::load);

        ServerConfigurationConnectionEvents.CONFIGURE.register((handler, server) -> {
            if (ServerConfigurationNetworking.canSend(handler, SettingsPayload.TYPE)) {
                ServerConfigurationNetworking.send(handler, FabricServerConfig.toPayload());
            } else {
                String language = ((ServerConfigurationPacketListenerImplAccessor) handler).getClientInformation().language();
                handler.disconnect(RealisticNametag.missingOnClientMessage(language));
            }
        });
    }
}
*///?} elif fabric {
/*import io.github.hikoma0000.realisticnametag.RealisticNametag;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.ServerLoginConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerLoginNetworking;

public class RealisticNametagFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        ServerLifecycleEvents.SERVER_STARTING.register(FabricServerConfig::load);

        ServerLoginConnectionEvents.QUERY_START.register((handler, server, sender, synchronizer) ->
                sender.sendPacket(SettingsPayload.CHANNEL, FabricServerConfig.toPayload().write()));

        ServerLoginNetworking.registerGlobalReceiver(SettingsPayload.CHANNEL, (server, handler, understood, buf, synchronizer, responseSender) -> {
            if (!understood) {
                handler.disconnect(RealisticNametag.missingOnClientMessage(RealisticNametag.DEFAULT_LANGUAGE));
            }
        });
    }
}
*///?}
