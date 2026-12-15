package fr.frostbreker.frostbackport.config;

import fr.frostbreker.frostbackport.FrostBackportLib;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Config(modid = FrostBackportLib.MOD_ID, name = "frostbackport")
@Mod.EventBusSubscriber(modid = FrostBackportLib.MOD_ID)
public final class FrostBackportConfig {
    @Config.Comment("Enable automatic cross-mod synergies when companion mods or OreDictionary entries are detected.")
    public static boolean enableCrossModSynergies = true;

    @Config.Comment("Force fallback recipes to remain enabled.")
    public static boolean forceFallbackRecipes = false;

    @Config.Comment("Hide items whose required companion feature or OreDict entry is missing from Creative tabs.")
    public static boolean hideUnavailableItemsInCreative = true;

    @Config.Comment({"List of feature IDs to disable (e.g. 'onetwentyone:crafter').",
            "A disabled feature loses its gated recipes and the natural/spawner spawns of its mobs;",
            "mods may also skip its world generation and loot (see each mod's README).",
            "Unknown IDs are logged at startup.",
            "Already registered blocks and items stay registered for world safety."})
    public static String[] disabledFeatures = new String[0];

    private FrostBackportConfig() {
    }

    @SubscribeEvent
    public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
        if (FrostBackportLib.MOD_ID.equals(event.getModID())) {
            ConfigManager.sync(FrostBackportLib.MOD_ID, Config.Type.INSTANCE);
        }
    }

    public static boolean isFeatureDisabledInConfig(String featureId) {
        if (disabledFeatures == null) return false;
        for (String id : disabledFeatures) {
            if (featureId.equals(id)) return true;
        }
        return false;
    }
}
