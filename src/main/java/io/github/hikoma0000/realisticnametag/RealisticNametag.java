package io.github.hikoma0000.realisticnametag;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.SharedConstants;
import net.minecraft.network.chat.Component;
//? if <1.19 {
/*import net.minecraft.network.chat.TextComponent;
*///?}

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

//? if neoforge {
import net.neoforged.fml.ModList;
//?} elif forge {
/*import net.minecraftforge.fml.ModList;
*///?} else {
/*import net.fabricmc.loader.api.FabricLoader;
*///?}

public class RealisticNametag {
    public static final String MOD_ID = "realisticnametag";
    public static final String NETWORK_VERSION = "3";
    public static final String DEFAULT_LANGUAGE = "en_us";
    private static final String MISSING_ON_CLIENT = "realisticnametag.disconnect.missing_on_client";

    //? if neoforge {
    private static final String LOADER_NAME = "NeoForge";
    //?} elif forge {
    /*private static final String LOADER_NAME = "Forge";
    *///?} else {
    /*private static final String LOADER_NAME = "Fabric";
    *///?}

    public static Component missingOnClientMessage(String language) {
        String format = translation(language).or(() -> translation(DEFAULT_LANGUAGE)).orElse(MISSING_ON_CLIENT);
        //? if >=1.21.6 {
        /*String message = String.format(format, modVersion(), LOADER_NAME, SharedConstants.getCurrentVersion().name());
        *///?} else {
        String message = String.format(format, modVersion(), LOADER_NAME, SharedConstants.getCurrentVersion().getName());
        //?}
        //? if >=1.19 {
        return Component.literal(message);
        //?} else {
        /*return new TextComponent(message);
        *///?}
    }

    private static Optional<String> translation(String language) {
        if (!language.matches("[a-z0-9_]+")) {
            return Optional.empty();
        }

        try (InputStream in = RealisticNametag.class.getResourceAsStream("/assets/" + MOD_ID + "/lang/" + language + ".json")) {
            if (in == null) {
                return Optional.empty();
            }
            JsonObject lang = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
            return Optional.ofNullable(lang.get(MISSING_ON_CLIENT)).map(JsonElement::getAsString);
        } catch (IOException | RuntimeException e) {
            return Optional.empty();
        }
    }

    private static String modVersion() {
        //? if neoforge || forge {
        return ModList.get().getModContainerById(MOD_ID).map(c -> c.getModInfo().getVersion().toString()).orElse("");
        //?} else {
        /*return FabricLoader.getInstance().getModContainer(MOD_ID).map(c -> c.getMetadata().getVersion().getFriendlyString()).orElse("");
        *///?}
    }
}
