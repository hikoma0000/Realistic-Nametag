package io.github.hikoma0000.realisticnametag.network;

//? if neoforge {
import io.github.hikoma0000.realisticnametag.RealisticNametag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record ModPresenceChecker() implements CustomPacketPayload {
    public static final ModPresenceChecker INSTANCE = new ModPresenceChecker();
    public static final CustomPacketPayload.Type<ModPresenceChecker> TYPE = new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(RealisticNametag.MOD_ID, "presence_check"));
    public static final StreamCodec<FriendlyByteBuf, ModPresenceChecker> STREAM_CODEC = StreamCodec.unit(INSTANCE);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
//?} elif forge {
/*import io.github.hikoma0000.realisticnametag.RealisticNametag;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

@SuppressWarnings("removal")
public class ModPresenceChecker {

    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(RealisticNametag.MOD_ID, "presence_check"),
            () -> RealisticNametag.NETWORK_VERSION,
            NetworkRegistry.acceptMissingOr(RealisticNametag.NETWORK_VERSION),
            RealisticNametag.NETWORK_VERSION::equals);

    public static void register() {
    }
}
*///?}
