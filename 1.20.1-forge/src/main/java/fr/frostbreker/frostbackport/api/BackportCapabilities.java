package fr.frostbreker.frostbackport.api;

import fr.frostbreker.frostbackport.config.FrostBackportConfig;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.ModList;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BooleanSupplier;

/**
 * Runtime capability and feature registry for cross-mod interoperability.
 */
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
            return ModList.get().isLoaded(modId);
        }
    }

    private static final Map<String, BooleanSupplier> FEATURES = new ConcurrentHashMap<>();
    private static final Map<ResourceLocation, String> ENTITY_FEATURES = new ConcurrentHashMap<>();

    private BackportCapabilities() {
    }

    /**
     * Registers a named feature gate (e.g. "onetwentyone:crafter").
     */
    public static void registerFeature(String featureId, BooleanSupplier enabledPredicate) {
        FEATURES.put(featureId, enabledPredicate);
    }

    /**
     * Registers a feature enabled by default unless disabled via FrostBackportConfig.
     */
    public static void registerFeature(String featureId) {
        registerFeature(featureId, () -> true);
    }

    /**
     * Returns whether the given feature ID is enabled.
     * Unregistered features default to true unless explicitly listed in disabledFeatures.
     */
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

    public static Set<String> getRegisteredFeatures() {
        return Collections.unmodifiableSet(FEATURES.keySet());
    }

    /**
     * Binds an entity type to a feature. While the feature is disabled, FrostBackportLib denies
     * the natural, chunk-generation, structure and spawner spawns of that entity.
     * Spawn eggs, commands, breeding and conversions still work.
     */
    public static void bindEntity(String featureId, ResourceLocation entityTypeId) {
        ENTITY_FEATURES.put(entityTypeId, featureId);
    }

    /**
     * Returns false when the entity type is bound to a disabled feature.
     */
    public static boolean isEntityEnabled(ResourceLocation entityTypeId) {
        String featureId = entityTypeId == null ? null : ENTITY_FEATURES.get(entityTypeId);
        return featureId == null || isFeatureEnabled(featureId);
    }
}
