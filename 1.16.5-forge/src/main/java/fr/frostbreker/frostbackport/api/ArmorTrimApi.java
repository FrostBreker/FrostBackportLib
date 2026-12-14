package fr.frostbreker.frostbackport.api;

import net.minecraft.item.Item;
import net.minecraft.tags.ITag;
import net.minecraft.util.ResourceLocation;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

public final class ArmorTrimApi {

    public static final class TrimPatternEntry {
        private final ResourceLocation id;
        private final Supplier<? extends Item> templateItem;

        public TrimPatternEntry(ResourceLocation id, Supplier<? extends Item> templateItem) {
            this.id = id;
            this.templateItem = templateItem;
        }

        public ResourceLocation id() {
            return id;
        }

        public Supplier<? extends Item> templateItem() {
            return templateItem;
        }
    }

    public static final class TrimMaterialEntry {
        private final ResourceLocation id;
        private final ITag.INamedTag<Item> ingredientTag;
        private final int colorRgb;

        public TrimMaterialEntry(ResourceLocation id, ITag.INamedTag<Item> ingredientTag, int colorRgb) {
            this.id = id;
            this.ingredientTag = ingredientTag;
            this.colorRgb = colorRgb;
        }

        public ResourceLocation id() {
            return id;
        }

        public ITag.INamedTag<Item> ingredientTag() {
            return ingredientTag;
        }

        public int colorRgb() {
            return colorRgb;
        }
    }

    private static final Map<ResourceLocation, TrimPatternEntry> PATTERNS = new ConcurrentHashMap<>();
    private static final Map<ResourceLocation, TrimMaterialEntry> MATERIALS = new ConcurrentHashMap<>();

    private ArmorTrimApi() {
    }

    public static void registerPattern(ResourceLocation patternId, Supplier<? extends Item> templateItem) {
        PATTERNS.put(patternId, new TrimPatternEntry(patternId, templateItem));
    }

    public static void registerMaterial(ResourceLocation materialId, ITag.INamedTag<Item> ingredientTag, int colorRgb) {
        MATERIALS.put(materialId, new TrimMaterialEntry(materialId, ingredientTag, colorRgb));
    }

    public static Collection<TrimPatternEntry> getPatterns() {
        return Collections.unmodifiableCollection(PATTERNS.values());
    }

    public static Collection<TrimMaterialEntry> getMaterials() {
        return Collections.unmodifiableCollection(MATERIALS.values());
    }
}
