package io.github.hikoma0000.realisticnametag.client.compat;

import net.minecraft.client.renderer.RenderType;

import java.util.Comparator;

public final class VoiceChatCompat {
    private static final String ICON_RENDER_TYPE = "intensity";

    public static final Comparator<RenderType> ICONS_LAST =
            Comparator.comparing(type -> type.toString().contains(ICON_RENDER_TYPE));

    private VoiceChatCompat() {
    }
}
