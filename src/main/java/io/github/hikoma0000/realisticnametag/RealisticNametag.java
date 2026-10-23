package io.github.hikoma0000.realisticnametag;

import net.minecraft.network.chat.Component;

public class RealisticNametag {
    public static final String MOD_ID = "realisticnametag";
    public static final String NETWORK_VERSION = "2";

    public static Component missingOnClientMessage() {
        return Component.translatableWithFallback(
                "realisticnametag.disconnect.missing_on_client",
                "This server requires Realistic Nametag (network version %s) to be installed on the client.",
                NETWORK_VERSION);
    }
}
