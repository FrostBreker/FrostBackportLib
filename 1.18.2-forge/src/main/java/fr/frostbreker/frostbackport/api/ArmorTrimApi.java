package fr.frostbreker.frostbackport.api;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

public final class ArmorTrimApi {

    public record TrimPatternEntry(ResourceLocation id, Supplier<? extends Item> templateItem) {
    }

    public record TrimMaterialEntry(ResourceLocation id, TagKey<Item> ingredientTag, int colorRgb) {
    }

    private static final Map<ResourceLocation, TrimPatternEntry> PATTERNS = new ConcurrentHashMap<>();
    private static final Map<ResourceLocation, TrimMaterialEntry> MATERIALS = new ConcurrentHashMap<>();

    private ArmorTrimApi() {
    }

    public static void registerPattern(ResourceLocation patternId, Supplier<? extends Item> templateItem) {
        PATTERNS.put(patternId, new TrimPatternEntry(patternId, templateItem));
    }

    public static void registerMaterial(ResourceLocation materialId, TagKey<Item> ingredientTag, int colorRgb) {
        MATERIALS.put(materialId, new TrimMaterialEntry(materialId, ingredientTag, colorRgb));
    }

    public static Collection<TrimPatternEntry> getPatterns() {
        return Collections.unmodifiableCollection(PATTERNS.values());
    }

    public static Collection<TrimMaterialEntry> getMaterials() {
        return Collections.unmodifiableCollection(MATERIALS.values());
    }
}
