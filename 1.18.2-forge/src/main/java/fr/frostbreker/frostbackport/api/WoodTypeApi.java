package fr.frostbreker.frostbackport.api;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.WoodType;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class WoodTypeApi {

    public record WoodEntry(ResourceLocation id, WoodType woodType) {
    }

    private static final Map<ResourceLocation, WoodEntry> WOODS = new ConcurrentHashMap<>();

    private WoodTypeApi() {
    }

    public static WoodEntry registerWood(String modId, String woodName) {
        ResourceLocation id = new ResourceLocation(modId, woodName);
        return WOODS.computeIfAbsent(id, key -> new WoodEntry(key, WoodType.register(WoodType.create(key.toString()))));
    }

    public static WoodEntry getWood(ResourceLocation id) {
        return WOODS.get(id);
    }

    public static Collection<WoodEntry> getRegisteredWoods() {
        return Collections.unmodifiableCollection(WOODS.values());
    }
}
