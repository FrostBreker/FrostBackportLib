package fr.frostbreker.frostbackport.api;

import cpw.mods.fml.common.Loader;
import net.minecraft.entity.Entity;
import fr.frostbreker.frostbackport.config.FrostBackportConfig;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Runtime feature registry. Same semantics as the other versions:
 * a feature is enabled unless it is listed in disabledFeatures or its predicate returns false.
 */
public final class BackportCapabilities {

    /** 1.7.10 has no java.util.function: minimal predicate interface. */
    public interface FeaturePredicate {
        boolean isEnabled();
    }

    private static final FeaturePredicate ALWAYS = new FeaturePredicate() {
        @Override
        public boolean isEnabled() {
            return true;
        }
    };

    private static final Map<String, FeaturePredicate> FEATURES = new ConcurrentHashMap<String, FeaturePredicate>();
    private static final Map<Class<? extends Entity>, String> ENTITY_FEATURES =
            new ConcurrentHashMap<Class<? extends Entity>, String>();

    private BackportCapabilities() {}

    public static void registerFeature(String featureId, FeaturePredicate enabledPredicate) {
        FEATURES.put(featureId, enabledPredicate);
    }

    public static void registerFeature(String featureId) {
        registerFeature(featureId, ALWAYS);
    }

    /**
     * Returns whether the given feature ID is enabled.
     * Unregistered features default to true unless explicitly listed in disabledFeatures.
     */
    public static boolean isFeatureEnabled(String featureId) {
        if (FrostBackportConfig.isFeatureDisabled(featureId)) {
            return false;
        }
        FeaturePredicate predicate = FEATURES.get(featureId);
        return predicate == null || predicate.isEnabled();
    }

    public static Set<String> getRegisteredFeatures() {
        return Collections.unmodifiableSet(FEATURES.keySet());
    }

    public static boolean areSynergiesEnabled() {
        return FrostBackportConfig.enableCrossModSynergies;
    }

    public static boolean isModLoaded(String modId) {
        return Loader.isModLoaded(modId);
    }

    /**
     * Binds an entity class to a feature. While the feature is disabled, FrostBackportLib denies
     * the natural and world-generation spawns of that entity. Spawn eggs still work.
     */
    public static void bindEntity(String featureId, Class<? extends Entity> entityClass) {
        ENTITY_FEATURES.put(entityClass, featureId);
    }

    public static boolean isEntityEnabled(Class<? extends Entity> entityClass) {
        String featureId = entityClass == null ? null : ENTITY_FEATURES.get(entityClass);
        return featureId == null || isFeatureEnabled(featureId);
    }
}
