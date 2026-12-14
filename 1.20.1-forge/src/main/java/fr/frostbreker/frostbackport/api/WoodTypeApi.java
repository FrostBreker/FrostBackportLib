package fr.frostbreker.frostbackport.api;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Safe namespaced WoodType & BlockSetType registration helper.
 * Always namespaces names as "<modid>:<wood>" to prevent collisions with vanilla or other mods
 * (such as Regions Unexplored).
 */
public final class WoodTypeApi {

    public record WoodEntry(ResourceLocation id, BlockSetType blockSetType, WoodType woodType) {
    }

    private static final Map<ResourceLocation, WoodEntry> WOODS = new ConcurrentHashMap<>();

    private WoodTypeApi() {
    }

    public static WoodEntry registerWood(String modId, String woodName) {
        ResourceLocation id = new ResourceLocation(modId, woodName);
        return WOODS.computeIfAbsent(id, key -> {
            BlockSetType setType = BlockSetType.register(new BlockSetType(key.toString()));
            WoodType woodType = WoodType.register(new WoodType(key.toString(), setType));
            return new WoodEntry(key, setType, woodType);
        });
    }

    public static WoodEntry getWood(ResourceLocation id) {
        return WOODS.get(id);
    }

    public static Collection<WoodEntry> getRegisteredWoods() {
        return Collections.unmodifiableCollection(WOODS.values());
    }
}
