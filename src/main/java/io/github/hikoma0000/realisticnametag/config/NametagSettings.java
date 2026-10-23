package io.github.hikoma0000.realisticnametag.config;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;

public final class NametagSettings {
    public static final boolean DEFAULT_DISABLE_MOD = false;
    public static final boolean DEFAULT_DISABLE_IN_SPECTATOR = true;

    //? if fabric {
    /*private static volatile boolean disableMod = DEFAULT_DISABLE_MOD;
    private static volatile boolean disableInSpectator = DEFAULT_DISABLE_IN_SPECTATOR;

    public static void apply(boolean disableMod, boolean disableInSpectator) {
        NametagSettings.disableMod = disableMod;
        NametagSettings.disableInSpectator = disableInSpectator;
    }

    public static void reset() {
        apply(DEFAULT_DISABLE_MOD, DEFAULT_DISABLE_IN_SPECTATOR);
    }
    *///?}

    private NametagSettings() {
    }

    public static boolean shouldApply() {
        if (disableMod()) {
            return false;
        }

        Player player = Minecraft.getInstance().player;
        return !(player != null && player.isSpectator() && disableInSpectator());
    }

    private static boolean disableMod() {
        //? if neoforge || forge {
        return ServerConfig.SPEC.isLoaded() ? ServerConfig.DISABLE_MOD.get() : DEFAULT_DISABLE_MOD;
        //?} else {
        /*return disableMod;
        *///?}
    }

    private static boolean disableInSpectator() {
        //? if neoforge || forge {
        return ServerConfig.SPEC.isLoaded() ? ServerConfig.DISABLE_IN_SPECTATOR.get() : DEFAULT_DISABLE_IN_SPECTATOR;
        //?} else {
        /*return disableInSpectator;
        *///?}
    }
}
