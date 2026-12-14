package fr.frostbreker.frostbackport.api;

import net.minecraft.item.Item;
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

        public ResourceLocation id() { return id; }
        public Supplier<? extends Item> templateItem() { return templateItem; }
    }

    private static final Map<ResourceLocation, TrimPatternEntry> PATTERNS = new ConcurrentHashMap<>();

    private ArmorTrimApi() {
    }

    public static void registerPattern(ResourceLocation patternId, Supplier<? extends Item> templateItem) {
        PATTERNS.put(patternId, new TrimPatternEntry(patternId, templateItem));
    }

    public static Collection<TrimPatternEntry> getPatterns() {
        return Collections.unmodifiableCollection(PATTERNS.values());
    }
}
