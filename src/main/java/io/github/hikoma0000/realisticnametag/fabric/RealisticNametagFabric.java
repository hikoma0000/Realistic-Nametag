package io.github.hikoma0000.realisticnametag.fabric;

//? if fabric {
/*import io.github.hikoma0000.realisticnametag.RealisticNametag;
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
                handler.disconnect(RealisticNametag.missingOnClientMessage());
            }
        });
    }
}
*///?}
