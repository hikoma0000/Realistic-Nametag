package io.github.hikoma0000.realisticnametag.fabric;

//? if fabric {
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

        WorldRenderEvents.AFTER_TRANSLUCENT.register(context -> DelayedNametagRenderer.INSTANCE.flush());
    }
}
*///?}
