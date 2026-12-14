package fr.frostbreker.frostbackport.api;

import fr.frostbreker.frostbackport.config.FrostBackportConfig;
import net.minecraftforge.fml.ModList;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BooleanSupplier;

public final class BackportCapabilities {

    public enum BackportMod {
        ONE_SEVENTEEN("oneseventeen"),
        ONE_EIGHTEEN("oneeighteen"),
        ONE_NINETEEN("onenineteen"),
        ONE_TWENTY("onetwenty"),
        ONE_TWENTY_ONE("onetwentyone");

        private final String modId;

        BackportMod(String modId) {
            this.modId = modId;
        }

        public String getModId() {
            return modId;
        }

        public boolean isLoaded() {
            return ModList.get().isLoaded(modId);
        }
    }

    private static final Map<String, BooleanSupplier> FEATURES = new ConcurrentHashMap<>();

    private BackportCapabilities() {
    }

    public static void registerFeature(String featureId, BooleanSupplier enabledPredicate) {
        FEATURES.put(featureId, enabledPredicate);
    }

    public static void registerFeature(String featureId) {
        registerFeature(featureId, () -> true);
    }

    public static boolean isFeatureEnabled(String featureId) {
        if (FrostBackportConfig.isFeatureDisabledInConfig(featureId)) {
            return false;
        }
        BooleanSupplier predicate = FEATURES.get(featureId);
        return predicate == null || predicate.getAsBoolean();
    }

    public static boolean areSynergiesEnabled() {
        try {
            return FrostBackportConfig.ENABLE_CROSS_MOD_SYNERGIES.get();
        } catch (IllegalStateException ignored) {
            return true;
        }
    }

    public static boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }
}
