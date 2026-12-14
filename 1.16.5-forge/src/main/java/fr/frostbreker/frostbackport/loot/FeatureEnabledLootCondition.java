package fr.frostbreker.frostbackport.loot;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import fr.frostbreker.frostbackport.api.BackportCapabilities;
import net.minecraft.loot.ILootSerializer;
import net.minecraft.loot.LootConditionType;
import net.minecraft.loot.LootContext;
import net.minecraft.loot.conditions.ILootCondition;
import net.minecraft.util.JSONUtils;

public final class FeatureEnabledLootCondition implements ILootCondition {
    private final String featureId;

    public FeatureEnabledLootCondition(String featureId) {
        this.featureId = featureId;
    }

    @Override
    public LootConditionType getType() {
        return ModLootConditions.FEATURE_ENABLED;
    }

    @Override
    public boolean test(LootContext lootContext) {
        return BackportCapabilities.isFeatureEnabled(featureId);
    }

    public static final class Serializer implements ILootSerializer<FeatureEnabledLootCondition> {
        @Override
        public void serialize(JsonObject json, FeatureEnabledLootCondition value, JsonSerializationContext ctx) {
            json.addProperty("feature", value.featureId);
        }

        @Override
        public FeatureEnabledLootCondition deserialize(JsonObject json, JsonDeserializationContext ctx) {
            return new FeatureEnabledLootCondition(JSONUtils.getAsString(json, "feature"));
        }
    }
}
