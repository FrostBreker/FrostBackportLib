package fr.frostbreker.frostbackport.event;

import fr.frostbreker.frostbackport.api.BackportCapabilities;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Set;

/**
 * Denies world spawns of entities bound to a disabled feature (see BackportCapabilities.bindEntity).
 */
public final class FeatureSpawnGate {
    private static final Set<String> GATED_REASONS = Set.of(
            "NATURAL", "CHUNK_GENERATION", "SPAWNER", "STRUCTURE", "PATROL", "JOCKEY", "REINFORCEMENT", "EVENT", "TRIAL_SPAWNER");

    private FeatureSpawnGate() {
    }

    @SubscribeEvent
    public static void onFinalizeSpawn(MobSpawnEvent.FinalizeSpawn event) {
        if (!GATED_REASONS.contains(event.getSpawnType().name())) {
            return;
        }
        EntityType<?> type = event.getEntity().getType();
        if (!BackportCapabilities.isEntityEnabled(ForgeRegistries.ENTITY_TYPES.getKey(type))) {
            event.setSpawnCancelled(true);
            event.setCanceled(true);
        }
    }
}
