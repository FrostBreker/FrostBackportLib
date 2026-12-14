package fr.frostbreker.frostbackport.api;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public final class WorldgenHelper {
    private WorldgenHelper() {
    }

    public static ResourceKey<Biome> biomeKey(String modId, String name) {
        return ResourceKey.create(Registry.BIOME_REGISTRY, new ResourceLocation(modId, name));
    }

    public static TagKey<Biome> biomeTag(String modId, String path) {
        return TagKey.create(Registry.BIOME_REGISTRY, new ResourceLocation(modId, path));
    }
}
