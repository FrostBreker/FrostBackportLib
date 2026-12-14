package fr.frostbreker.frostbackport.api;

import net.minecraft.item.Item;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class ArmorTrimApi {
    public static final class TrimPatternEntry {
        private final String id;
        private final Item templateItem;

        public TrimPatternEntry(String id, Item templateItem) {
            this.id = id;
            this.templateItem = templateItem;
        }

        public String id() { return id; }
        public Item templateItem() { return templateItem; }
    }

    private static final Map<String, TrimPatternEntry> PATTERNS = new ConcurrentHashMap<String, TrimPatternEntry>();

    private ArmorTrimApi() {}

    public static void registerPattern(String id, Item templateItem) {
        PATTERNS.put(id, new TrimPatternEntry(id, templateItem));
    }

    public static Collection<TrimPatternEntry> getPatterns() {
        return Collections.unmodifiableCollection(PATTERNS.values());
    }
}
