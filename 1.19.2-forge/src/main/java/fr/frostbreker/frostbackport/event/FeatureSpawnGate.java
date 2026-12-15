package fr.frostbreker.frostbackport.event;

import fr.frostbreker.frostbackport.api.BackportCapabilities;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Set;

/**
 * Denies world spawns of entities bound to a disabled feature (see BackportCapabilities.bindEntity).
 */
public final class FeatureSpawnGate {
    private static final Set<String> GATED_REASONS = Set.of(
            "NATURAL", "CHUNK_GENERATION", "SPAWNER", "STRUCTURE", "PATROL", "JOCKEY", "REINFORCEMENT", "EVENT");

    private FeatureSpawnGate() {
    }

    @SubscribeEvent
    public static void onCheckSpawn(LivingSpawnEvent.CheckSpawn event) {
        if (event.getSpawnReason() == null || !GATED_REASONS.contains(event.getSpawnReason().name())) {
            return;
        }
        EntityType<?> type = event.getEntity().getType();
        if (!BackportCapabilities.isEntityEnabled(ForgeRegistries.ENTITY_TYPES.getKey(type))) {
            event.setResult(Event.Result.DENY);
        }
    }
}
