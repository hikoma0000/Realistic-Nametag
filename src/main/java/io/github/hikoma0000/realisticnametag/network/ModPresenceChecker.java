package io.github.hikoma0000.realisticnametag.network;

//? if neoforge && >=1.20.5 {
import io.github.hikoma0000.realisticnametag.RealisticNametag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record ModPresenceChecker() implements CustomPacketPayload {
    public static final ModPresenceChecker INSTANCE = new ModPresenceChecker();
    public static final CustomPacketPayload.Type<ModPresenceChecker> TYPE = new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(RealisticNametag.MOD_ID, "presence_check/v" + RealisticNametag.NETWORK_VERSION));
    public static final StreamCodec<FriendlyByteBuf, ModPresenceChecker> STREAM_CODEC = StreamCodec.unit(INSTANCE);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
//?} elif neoforge {
/*import io.github.hikoma0000.realisticnametag.RealisticNametag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record ModPresenceChecker() implements CustomPacketPayload {
    public static final ModPresenceChecker INSTANCE = new ModPresenceChecker();
    public static final ResourceLocation ID = new ResourceLocation(RealisticNametag.MOD_ID, "presence_check/v" + RealisticNametag.NETWORK_VERSION);

    public static ModPresenceChecker read(FriendlyByteBuf buf) {
        return INSTANCE;
    }

    @Override
    public void write(FriendlyByteBuf buf) {
    }

    @Override
    public ResourceLocation id() {
        return ID;
    }
}
*///?} elif forge {
/*import io.github.hikoma0000.realisticnametag.RealisticNametag;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

@SuppressWarnings("removal")
public class ModPresenceChecker {

    public static final ResourceLocation NAME = new ResourceLocation(RealisticNametag.MOD_ID, "presence_check");
    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
            NAME,
            () -> RealisticNametag.NETWORK_VERSION,
            version -> true,
            version -> true);

    public static void register() {
    }
}
*///?}
