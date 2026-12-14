package fr.frostbreker.frostbackport.loot;

import fr.frostbreker.frostbackport.FrostBackportLib;
import net.minecraft.loot.LootConditionType;
import net.minecraft.util.registry.Registry;

public final class ModLootConditions {
    public static LootConditionType FEATURE_ENABLED;

    private ModLootConditions() {
    }

    public static void register() {
        FEATURE_ENABLED = Registry.register(
                Registry.LOOT_CONDITION_TYPE,
                FrostBackportLib.id("feature_enabled"),
                new LootConditionType(new FeatureEnabledLootCondition.Serializer()));
    }
}
