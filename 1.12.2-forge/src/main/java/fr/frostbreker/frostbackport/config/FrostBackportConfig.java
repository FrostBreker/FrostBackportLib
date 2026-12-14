package fr.frostbreker.frostbackport.config;

import fr.frostbreker.frostbackport.FrostBackportLib;
import net.minecraftforge.common.config.Config;

@Config(modid = FrostBackportLib.MOD_ID, name = "frostbackport")
public final class FrostBackportConfig {
    @Config.Comment("Enable automatic cross-mod synergies when companion mods or OreDictionary entries are detected.")
    public static boolean enableCrossModSynergies = true;

    @Config.Comment("Force fallback recipes to remain enabled.")
    public static boolean forceFallbackRecipes = false;

    @Config.Comment("Hide items whose required companion feature or OreDict entry is missing from Creative tabs.")
    public static boolean hideUnavailableItemsInCreative = true;

    @Config.Comment("List of feature IDs to disable (e.g. 'onetwentyone:crafter').")
    public static String[] disabledFeatures = new String[0];

    private FrostBackportConfig() {
    }

    public static boolean isFeatureDisabledInConfig(String featureId) {
        if (disabledFeatures == null) return false;
        for (String id : disabledFeatures) {
            if (featureId.equals(id)) return true;
        }
        return false;
    }
}
