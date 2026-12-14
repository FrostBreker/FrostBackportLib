package fr.frostbreker.frostbackport.loot;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import fr.frostbreker.frostbackport.api.BackportCapabilities;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

public final class FeatureEnabledLootCondition implements LootItemCondition {
    private final String featureId;

    public FeatureEnabledLootCondition(String featureId) {
        this.featureId = featureId;
    }

    @Override
    public LootItemConditionType getType() {
        return ModLootConditions.FEATURE_ENABLED.get();
    }

    @Override
    public boolean test(LootContext lootContext) {
        return BackportCapabilities.isFeatureEnabled(featureId);
    }

    public static LootItemCondition.Builder featureEnabled(String featureId) {
        return () -> new FeatureEnabledLootCondition(featureId);
    }

    public static final class Serializer implements net.minecraft.world.level.storage.loot.Serializer<FeatureEnabledLootCondition> {
        @Override
        public void serialize(JsonObject json, FeatureEnabledLootCondition value, JsonSerializationContext ctx) {
            json.addProperty("feature", value.featureId);
        }

        @Override
        public FeatureEnabledLootCondition deserialize(JsonObject json, JsonDeserializationContext ctx) {
            return new FeatureEnabledLootCondition(GsonHelper.getAsString(json, "feature"));
        }
    }
}
