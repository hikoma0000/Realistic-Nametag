package io.github.hikoma0000.realisticnametag.fabric;

//? if fabric && >=1.21.9 {
/*import io.github.hikoma0000.realisticnametag.config.NametagSettings;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientConfigurationConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientConfigurationNetworking;

public class RealisticNametagFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientConfigurationConnectionEvents.INIT.register((handler, client) -> NametagSettings.reset());
        ClientConfigurationNetworking.registerGlobalReceiver(SettingsPayload.TYPE,
                (payload, context) -> NametagSettings.apply(payload.disableMod(), payload.disableInSpectator()));
    }
}
*///?} elif fabric && >=1.20.5 {
/*import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import io.github.hikoma0000.realisticnametag.config.NametagSettings;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientConfigurationConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientConfigurationNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;

public class RealisticNametagFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientConfigurationConnectionEvents.INIT.register((handler, client) -> NametagSettings.reset());
        ClientConfigurationNetworking.registerGlobalReceiver(SettingsPayload.TYPE,
                (payload, context) -> NametagSettings.apply(payload.disableMod(), payload.disableInSpectator()));

        WorldRenderEvents.AFTER_ENTITIES.register(context -> DelayedNametagRenderer.INSTANCE.flush());
    }
}
*///?} elif fabric {
/*import io.github.hikoma0000.realisticnametag.client.DelayedNametagRenderer;
import io.github.hikoma0000.realisticnametag.config.NametagSettings;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientLoginConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientLoginNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;

import java.util.concurrent.CompletableFuture;

public class RealisticNametagFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientLoginConnectionEvents.INIT.register((handler, client) -> NametagSettings.reset());
        ClientLoginNetworking.registerGlobalReceiver(SettingsPayload.CHANNEL, (client, handler, buf, listenerAdder) -> {
            SettingsPayload payload = SettingsPayload.read(buf);
            NametagSettings.apply(payload.disableMod(), payload.disableInSpectator());
            return CompletableFuture.completedFuture(PacketByteBufs.empty());
        });

        WorldRenderEvents.AFTER_ENTITIES.register(context -> DelayedNametagRenderer.INSTANCE.flush());
    }
}
*///?}
