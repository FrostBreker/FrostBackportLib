package fr.frostbreker.frostbackport.condition;

import com.google.gson.JsonObject;
import fr.frostbreker.frostbackport.FrostBackportLib;
import fr.frostbreker.frostbackport.api.BackportCapabilities;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.common.crafting.conditions.IConditionSerializer;

public final class FeatureEnabledCondition implements ICondition {
    public static final ResourceLocation ID = FrostBackportLib.id("feature_enabled");

    private final String featureId;

    public FeatureEnabledCondition(String featureId) {
        this.featureId = featureId;
    }

    @Override
    public ResourceLocation getID() {
        return ID;
    }

    @Override
    public boolean test() {
        return BackportCapabilities.isFeatureEnabled(featureId);
    }

    @Override
    public boolean test(IContext context) {
        return BackportCapabilities.isFeatureEnabled(featureId);
    }

    public static final class Serializer implements IConditionSerializer<FeatureEnabledCondition> {
        public static final Serializer INSTANCE = new Serializer();

        @Override
        public void write(JsonObject json, FeatureEnabledCondition value) {
            json.addProperty("feature", value.featureId);
        }

        @Override
        public FeatureEnabledCondition read(JsonObject json) {
            return new FeatureEnabledCondition(GsonHelper.getAsString(json, "feature"));
        }

        @Override
        public ResourceLocation getID() {
            return ID;
        }
    }
}
