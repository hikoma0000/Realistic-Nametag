plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "1.21.1-neoforge"

stonecutter parameters {
    val loader = current.project.substringAfter('-')

    constants {
        match(loader, "fabric", "neoforge", "forge")
    }

    replacements {
        string(current.parsed < "1.21") {
            replace("fromNamespaceAndPath(", "tryBuild(")
        }
        string(current.parsed < "1.20.5") {
            replace("net.neoforged.fml.common.EventBusSubscriber;", "net.neoforged.fml.common.Mod.EventBusSubscriber;")
        }
        string(current.parsed >= "1.21.11") {
            replace("ResourceLocation", "Identifier")
            replace("net.minecraft.client.renderer.RenderType;", "net.minecraft.client.renderer.rendertype.RenderType;")
        }
        string(current.parsed >= "26.1") {
            replace("PayloadTypeRegistry.configurationS2C()", "PayloadTypeRegistry.clientboundConfiguration()")
        }
        string(current.parsed >= "26.3") {
            replace("ModConfig.Type.SERVER", "ModConfig.Type.SYNCED")
        }
    }
}
