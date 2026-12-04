package io.github.hikoma0000.realisticnametag.client.compat;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.function.BooleanSupplier;

public final class IrisCompat {
    private static final BooleanSupplier SHADOW_PASS = shadowPassCheck();

    private IrisCompat() {
    }

    public static boolean isShadowPass() {
        return SHADOW_PASS.getAsBoolean();
    }

    private static BooleanSupplier shadowPassCheck() {
        try {
            Class<?> api = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
            Object instance = api.getMethod("getInstance").invoke(null);
            MethodHandle handle = MethodHandles.publicLookup()
                    .findVirtual(api, "isRenderingShadowPass", MethodType.methodType(boolean.class))
                    .bindTo(instance);
            return () -> {
                try {
                    return (boolean) handle.invokeExact();
                } catch (Throwable e) {
                    return false;
                }
            };
        } catch (ReflectiveOperationException e) {
            return () -> false;
        }
    }
}
