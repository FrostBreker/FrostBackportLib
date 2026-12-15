package fr.frostbreker.frostbackport.config;

import net.minecraftforge.common.config.Configuration;

import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class FrostBackportConfig {
    public static boolean enableCrossModSynergies = true;
    public static boolean forceFallbackRecipes = false;
    private static final Set<String> DISABLED_FEATURES = new HashSet<>();

    private FrostBackportConfig() {}

    public static void load(File file) {
        Configuration cfg = new Configuration(file);
        cfg.load();
        enableCrossModSynergies = cfg.getBoolean("enableCrossModSynergies", "general", true,
                "Enable automatic cross-mod synergies between FrostBackport mods.");
        forceFallbackRecipes = cfg.getBoolean("forceFallbackRecipes", "general", false,
                "Force fallback recipes even when companion materials are present.");
        String[] disabled = cfg.getStringList("disabledFeatures", "general", new String[0],
                "Feature IDs to disable (e.g. netherite:respawn_anchor). A disabled feature loses its gated recipes, "
                        + "the natural spawns of its mobs, and any world generation the mod gates. Unknown IDs are logged at startup.");
        DISABLED_FEATURES.clear();
        Collections.addAll(DISABLED_FEATURES, disabled);
        if (cfg.hasChanged()) cfg.save();
    }

    public static Set<String> getDisabledFeatures() {
        return Collections.unmodifiableSet(DISABLED_FEATURES);
    }

    public static boolean isFeatureDisabled(String featureId) {
        return DISABLED_FEATURES.contains(featureId);
    }
}
