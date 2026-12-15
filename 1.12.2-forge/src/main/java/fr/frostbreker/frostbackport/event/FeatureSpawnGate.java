package fr.frostbreker.frostbackport.event;

import fr.frostbreker.frostbackport.FrostBackportLib;
import fr.frostbreker.frostbackport.api.BackportCapabilities;
import net.minecraft.entity.EntityList;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/**
 * Denies natural, world-generation and spawner spawns of entities bound to a disabled feature.
 */
@Mod.EventBusSubscriber(modid = FrostBackportLib.MOD_ID)
public final class FeatureSpawnGate {
    private FeatureSpawnGate() {
    }

    @SubscribeEvent
    public static void onCheckSpawn(LivingSpawnEvent.CheckSpawn event) {
        if (!BackportCapabilities.isEntityEnabled(EntityList.getKey(event.getEntity()))) {
            event.setResult(Event.Result.DENY);
        }
    }
}
