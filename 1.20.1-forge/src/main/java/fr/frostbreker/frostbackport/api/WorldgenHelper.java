package fr.frostbreker.frostbackport.api;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.structure.Structure;

/**
 * Shared worldgen key and tag helpers to keep biome/structure registration deterministic
 * and avoid conflicts across multiple FrostBackport mods.
 */
public final class WorldgenHelper {
    private WorldgenHelper() {
    }

    public static ResourceKey<Biome> biomeKey(String modId, String name) {
        return ResourceKey.create(Registries.BIOME, new ResourceLocation(modId, name));
    }

    public static ResourceKey<Structure> structureKey(String modId, String name) {
        return ResourceKey.create(Registries.STRUCTURE, new ResourceLocation(modId, name));
    }

    public static TagKey<Biome> biomeTag(String modId, String path) {
        return TagKey.create(Registries.BIOME, new ResourceLocation(modId, path));
    }
}
