package com.davidblackcn.buildupvitals.compat.farmersdelight;

import java.util.List;
import net.fabricmc.loader.api.FabricLoader;

/** Mixin-bootstrap safe: use only Loader metadata, never Minecraft or runtime adapter classes. */
public final class FarmersDelightVersion {
    public static final String MOD_ID = "farmersdelight";
    static final List<String> SUPPORTED_VERSIONS = List.of(
            "26.4-3.6.30+refabricated", "26.4-3.6.31+refabricated");

    private FarmersDelightVersion() { }

    public static boolean supported() {
        return FabricLoader.getInstance().getModContainer(MOD_ID)
                .map(mod -> SUPPORTED_VERSIONS.contains(mod.getMetadata().getVersion().getFriendlyString())).orElse(false);
    }
}
