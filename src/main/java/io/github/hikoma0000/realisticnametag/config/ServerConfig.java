package io.github.hikoma0000.realisticnametag.config;

//? if neoforge {
import net.neoforged.neoforge.common.ModConfigSpec;

public class ServerConfig {

    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.BooleanValue DISABLE_MOD;
    public static final ModConfigSpec.BooleanValue DISABLE_IN_SPECTATOR;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.comment("General settings for Realistic Nametag").push("general");

        DISABLE_MOD = builder
                .comment("Set to true to completely disable the mod's features.")
                .translation("realisticnametag.config.disableMOD")
                .define("disableMOD", NametagSettings.DEFAULT_DISABLE_MOD);

        DISABLE_IN_SPECTATOR = builder
                .comment("If true, the mod's features will be disabled while in spectator mode.")
                .translation("realisticnametag.config.disableInSpectator")
                .define("disableInSpectator", NametagSettings.DEFAULT_DISABLE_IN_SPECTATOR);

        builder.pop();

        SPEC = builder.build();
    }
}
//?} elif forge {
/*import net.minecraftforge.common.ForgeConfigSpec;

public class ServerConfig {

    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue DISABLE_MOD;
    public static final ForgeConfigSpec.BooleanValue DISABLE_IN_SPECTATOR;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.comment("General settings for Realistic Nametag").push("general");

        DISABLE_MOD = builder
                .comment("Set to true to completely disable the mod's features.")
                .translation("realisticnametag.config.disableMOD")
                .define("disableMOD", NametagSettings.DEFAULT_DISABLE_MOD);

        DISABLE_IN_SPECTATOR = builder
                .comment("If true, the mod's features will be disabled while in spectator mode.")
                .translation("realisticnametag.config.disableInSpectator")
                .define("disableInSpectator", NametagSettings.DEFAULT_DISABLE_IN_SPECTATOR);

        builder.pop();

        SPEC = builder.build();
    }
}
*///?}
