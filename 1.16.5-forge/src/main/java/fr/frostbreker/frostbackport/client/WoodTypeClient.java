package fr.frostbreker.frostbackport.client;

import fr.frostbreker.frostbackport.api.WoodTypeApi;
import net.minecraft.client.renderer.Atlases;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

/**
 * Client-only: registers the sign materials of every WoodTypeApi wood so modded signs render
 * with their own texture instead of a missing texture.
 */
public final class WoodTypeClient {
    private WoodTypeClient() {
    }

    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            for (WoodTypeApi.WoodEntry entry : WoodTypeApi.getRegisteredWoods()) {
                Atlases.addWoodType(entry.woodType());
            }
        });
    }
}
