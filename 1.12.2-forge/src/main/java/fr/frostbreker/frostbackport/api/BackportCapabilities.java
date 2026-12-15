package fr.frostbreker.frostbackport.api;

import fr.frostbreker.frostbackport.config.FrostBackportConfig;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BooleanSupplier;

public final class BackportCapabilities {

    public enum BackportMod {
        CAVES_AND_CLIFFS("cavesandcliffs"),
        NETHER_UPDATE("netherite"),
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
            return Loader.isModLoaded(modId);
        }
    }

    private static final Map<String, BooleanSupplier> FEATURES = new ConcurrentHashMap<>();
    private static final Map<ResourceLocation, String> ENTITY_FEATURES = new ConcurrentHashMap<>();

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
        return FrostBackportConfig.enableCrossModSynergies;
    }

    public static boolean isModLoaded(String modId) {
        return Loader.isModLoaded(modId);
    }

    public static Set<String> getRegisteredFeatures() {
        return Collections.unmodifiableSet(FEATURES.keySet());
    }

    /**
     * Binds an entity to a feature. While the feature is disabled, FrostBackportLib denies
     * the natural, world-generation and spawner spawns of that entity. Spawn eggs still work.
     */
    public static void bindEntity(String featureId, ResourceLocation entityId) {
        ENTITY_FEATURES.put(entityId, featureId);
    }

    public static boolean isEntityEnabled(ResourceLocation entityId) {
        String featureId = entityId == null ? null : ENTITY_FEATURES.get(entityId);
        return featureId == null || isFeatureEnabled(featureId);
    }
}
