package fr.frostbreker.frostbackport.api;

import fr.frostbreker.frostbackport.config.FrostBackportConfig;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class BackportCapabilities {
    private static final Set<String> FEATURES = Collections.newSetFromMap(new ConcurrentHashMap<String, Boolean>());

    private BackportCapabilities() {}

    public static void registerFeature(String featureId) {
        FEATURES.add(featureId);
    }

    public static boolean isFeatureEnabled(String featureId) {
        return FEATURES.contains(featureId) && !FrostBackportConfig.isFeatureDisabled(featureId);
    }

    public static Set<String> getRegisteredFeatures() {
        return Collections.unmodifiableSet(FEATURES);
    }
}
