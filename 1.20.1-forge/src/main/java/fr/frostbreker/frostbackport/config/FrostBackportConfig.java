package fr.frostbreker.frostbackport.config;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.Collections;
import java.util.List;

public final class FrostBackportConfig {
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.BooleanValue ENABLE_CROSS_MOD_SYNERGIES;
    public static final ForgeConfigSpec.BooleanValue FORCE_FALLBACK_RECIPES;
    public static final ForgeConfigSpec.BooleanValue HIDE_UNAVAILABLE_ITEMS_IN_CREATIVE;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> DISABLED_FEATURES;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.comment("FrostBackportLib — Unified configuration for the FrostBackport ecosystem")
                .push("general");

        ENABLE_CROSS_MOD_SYNERGIES = builder
                .comment("When true, FrostBackport mods automatically unlock cross-version recipes, trims, and features when companion mods or compatible 3rd-party tags are detected.")
                .define("enableCrossModSynergies", true);

        FORCE_FALLBACK_RECIPES = builder
                .comment("When true, fallback recipes (intended for older MC versions without certain materials) are always enabled alongside or instead of tag-gated recipes.")
                .define("forceFallbackRecipes", false);

        HIDE_UNAVAILABLE_ITEMS_IN_CREATIVE = builder
                .comment("When true, items whose required companion feature or tag is missing are hidden from Creative tabs. Their registry IDs remain registered for world safety.")
                .define("hideUnavailableItemsInCreative", true);

        DISABLED_FEATURES = builder
                .comment("List of feature IDs to disable (e.g. 'onetwentyone:crafter'). A disabled feature loses its gated recipes and the natural/structure/spawner spawns of its mobs; mods may also skip its structures, loot and Creative tab entries. Registry entries are kept for world safety. Unknown IDs are logged at startup.")
                .defineListAllowEmpty("disabledFeatures", Collections.emptyList(), o -> o instanceof String);

        builder.pop();
        SPEC = builder.build();
    }

    private FrostBackportConfig() {
    }

    public static boolean isFeatureDisabledInConfig(String featureId) {
        try {
            return DISABLED_FEATURES.get().contains(featureId);
        } catch (IllegalStateException ignored) {
            return false;
        }
    }
}
