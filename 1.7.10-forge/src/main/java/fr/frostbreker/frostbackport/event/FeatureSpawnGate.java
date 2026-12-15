package fr.frostbreker.frostbackport.event;

import cpw.mods.fml.common.eventhandler.Event;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import fr.frostbreker.frostbackport.api.BackportCapabilities;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;

/**
 * Denies natural and world-generation spawns of entities bound to a disabled feature.
 */
public final class FeatureSpawnGate {
    @SubscribeEvent
    public void onCheckSpawn(LivingSpawnEvent.CheckSpawn event) {
        if (!BackportCapabilities.isEntityEnabled(event.entityLiving.getClass())) {
            event.setResult(Event.Result.DENY);
        }
    }
}
