package io.github.hikoma0000.realisticnametag.fabric;

//? if fabric {
/*import com.mojang.logging.LogUtils;
import io.github.hikoma0000.realisticnametag.config.NametagSettings;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.LevelResource;
import org.slf4j.Logger;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class FabricServerConfig {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String FILE_NAME = "realisticnametag-server.toml";
    private static final String KEY_DISABLE_MOD = "disableMOD";
    private static final String KEY_DISABLE_IN_SPECTATOR = "disableInSpectator";

    private static boolean disableMod = NametagSettings.DEFAULT_DISABLE_MOD;
    private static boolean disableInSpectator = NametagSettings.DEFAULT_DISABLE_IN_SPECTATOR;

    public static void load(MinecraftServer server) {
        Path file = server.getWorldPath(LevelResource.ROOT).resolve("serverconfig").resolve(FILE_NAME);
        disableMod = NametagSettings.DEFAULT_DISABLE_MOD;
        disableInSpectator = NametagSettings.DEFAULT_DISABLE_IN_SPECTATOR;

        if (Files.notExists(file)) {
            write(file);
            return;
        }

        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(file)) {
            properties.load(reader);
        } catch (IOException e) {
            LOGGER.warn("Failed to read {}, using defaults", file, e);
            return;
        }
        disableMod = Boolean.parseBoolean(properties.getProperty(KEY_DISABLE_MOD, String.valueOf(disableMod)).trim());
        disableInSpectator = Boolean.parseBoolean(properties.getProperty(KEY_DISABLE_IN_SPECTATOR, String.valueOf(disableInSpectator)).trim());
    }

    public static SettingsPayload toPayload() {
        return new SettingsPayload(disableMod, disableInSpectator);
    }

    private static void write(Path file) {
        String content = """
                #General settings for Realistic Nametag
                [general]
                \t#Set to true to completely disable the mod's features.
                \t%s = %s
                \t#If true, the mod's features will be disabled while in spectator mode.
                \t%s = %s
                """.formatted(KEY_DISABLE_MOD, disableMod, KEY_DISABLE_IN_SPECTATOR, disableInSpectator);
        try {
            Files.createDirectories(file.getParent());
            Files.writeString(file, content);
        } catch (IOException e) {
            LOGGER.warn("Failed to write {}", file, e);
        }
    }
}
*///?}
