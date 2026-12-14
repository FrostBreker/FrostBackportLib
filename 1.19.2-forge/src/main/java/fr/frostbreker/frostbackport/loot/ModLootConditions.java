package fr.frostbreker.frostbackport.loot;

import fr.frostbreker.frostbackport.FrostBackportLib;
import net.minecraft.core.Registry;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModLootConditions {
    public static final DeferredRegister<LootItemConditionType> LOOT_CONDITIONS =
            DeferredRegister.create(Registry.LOOT_ITEM_REGISTRY, FrostBackportLib.MOD_ID);

    public static final RegistryObject<LootItemConditionType> FEATURE_ENABLED =
            LOOT_CONDITIONS.register("feature_enabled",
                    () -> new LootItemConditionType(new FeatureEnabledLootCondition.Serializer()));

    private ModLootConditions() {
    }

    public static void register(IEventBus eventBus) {
        LOOT_CONDITIONS.register(eventBus);
    }
}
