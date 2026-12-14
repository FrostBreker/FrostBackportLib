package fr.frostbreker.frostbackport.condition;

import com.google.gson.JsonObject;
import fr.frostbreker.frostbackport.api.BackportCapabilities;
import fr.frostbreker.frostbackport.api.BackportTags;
import fr.frostbreker.frostbackport.config.FrostBackportConfig;
import net.minecraft.util.JsonUtils;
import net.minecraftforge.common.crafting.IConditionFactory;
import net.minecraftforge.common.crafting.JsonContext;

import java.util.function.BooleanSupplier;

public class OreDictPresentConditionFactory implements IConditionFactory {
    @Override
    public BooleanSupplier parse(JsonContext context, JsonObject json) {
        String ore = JsonUtils.getString(json, "ore");
        boolean invert = JsonUtils.getBoolean(json, "invert", false);
        return () -> {
            if (invert && FrostBackportConfig.forceFallbackRecipes) return true;
            if (!BackportCapabilities.areSynergiesEnabled()) return invert;
            boolean present = BackportTags.hasItems(ore);
            return invert ? !present : present;
        };
    }
}
