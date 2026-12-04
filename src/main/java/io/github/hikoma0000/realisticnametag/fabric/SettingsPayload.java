package io.github.hikoma0000.realisticnametag.fabric;

//? if fabric && >=1.20.5 {
/*import io.github.hikoma0000.realisticnametag.RealisticNametag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record SettingsPayload(boolean disableMod, boolean disableInSpectator) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<SettingsPayload> TYPE = new CustomPacketPayload.Type<>(
            ResourceLocation.fromNamespaceAndPath(RealisticNametag.MOD_ID, "settings/v" + RealisticNametag.NETWORK_VERSION));
    public static final StreamCodec<FriendlyByteBuf, SettingsPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, SettingsPayload::disableMod,
            ByteBufCodecs.BOOL, SettingsPayload::disableInSpectator,
            SettingsPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
*///?} elif fabric {
/*import io.github.hikoma0000.realisticnametag.RealisticNametag;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public record SettingsPayload(boolean disableMod, boolean disableInSpectator) {
    public static final ResourceLocation CHANNEL = new ResourceLocation(RealisticNametag.MOD_ID, "settings/v" + RealisticNametag.NETWORK_VERSION);

    public static SettingsPayload read(FriendlyByteBuf buf) {
        return new SettingsPayload(buf.readBoolean(), buf.readBoolean());
    }

    public FriendlyByteBuf write() {
        FriendlyByteBuf buf = PacketByteBufs.create();
        buf.writeBoolean(disableMod);
        buf.writeBoolean(disableInSpectator);
        return buf;
    }
}
*///?}
