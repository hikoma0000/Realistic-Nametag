package io.github.hikoma0000.realisticnametag.mixin.network;

//? if forge {
/*import io.github.hikoma0000.realisticnametag.RealisticNametag;
import io.github.hikoma0000.realisticnametag.network.ModPresenceChecker;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import net.minecraft.server.network.ServerLoginPacketListenerImpl;
import net.minecraftforge.network.ConnectionData;
import net.minecraftforge.network.NetworkHooks;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerLoginPacketListenerImpl.class)
public abstract class ServerLoginPacketListenerImplMixin {
    @Shadow
    @Final
    Connection connection;

    @Shadow
    public abstract void disconnect(Component reason);

    @Inject(method = "handleAcceptedLogin", at = @At("HEAD"), cancellable = true)
    private void realisticnametag$requireMod(CallbackInfo ci) {
        ConnectionData data = NetworkHooks.getConnectionData(connection);
        if (data == null || !RealisticNametag.NETWORK_VERSION.equals(data.getChannels().get(ModPresenceChecker.NAME))) {
            disconnect(RealisticNametag.missingOnClientMessage(RealisticNametag.DEFAULT_LANGUAGE));
            ci.cancel();
        }
    }
}
*///?}
