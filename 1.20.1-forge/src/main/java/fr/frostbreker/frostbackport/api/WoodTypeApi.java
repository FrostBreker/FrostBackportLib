package fr.frostbreker.frostbackport.api;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import java.util.function.Function;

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

    /**
     * Registers a wood with the default (oak-like) sounds.
     */
    public static WoodEntry registerWood(String modId, String woodName) {
        return registerWood(modId, woodName, BlockSetType::new, WoodType::new);
    }

    /**
     * Registers a wood with custom sounds, for woods that do not sound like oak
     * (cherry and bamboo, for example). The factories receive the namespaced name
     * "<modid>:<wood>" and must use it as the type name.
     *
     * Example: {@code registerWood(MODID, "cherry",
     *     name -> new BlockSetType(name, true, SoundType.CHERRY_WOOD, ...),
     *     (name, set) -> new WoodType(name, set, SoundType.CHERRY_WOOD, SoundType.CHERRY_WOOD_HANGING_SIGN, ...))}
     */
    public static WoodEntry registerWood(String modId, String woodName,
                                         Function<String, BlockSetType> blockSetTypeFactory,
                                         BiFunction<String, BlockSetType, WoodType> woodTypeFactory) {
        ResourceLocation id = new ResourceLocation(modId, woodName);
        return WOODS.computeIfAbsent(id, key -> {
            BlockSetType setType = BlockSetType.register(blockSetTypeFactory.apply(key.toString()));
            WoodType woodType = WoodType.register(woodTypeFactory.apply(key.toString(), setType));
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
