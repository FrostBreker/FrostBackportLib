package fr.frostbreker.frostbackport;

import fr.frostbreker.frostbackport.api.BackportCapabilities;
import fr.frostbreker.frostbackport.config.FrostBackportConfig;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = FrostBackportLib.MOD_ID, name = "FrostBackportLib", version = "1.0.1-1.12.2", acceptedMinecraftVersions = "[1.12.2]")
public class FrostBackportLib {
    public static final String MOD_ID = "frostbackport";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        LOGGER.info("FrostBackportLib 1.12.2 initialized!");
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        if (FrostBackportConfig.disabledFeatures == null) return;
        for (String featureId : FrostBackportConfig.disabledFeatures) {
            if (!BackportCapabilities.getRegisteredFeatures().contains(featureId)) {
                LOGGER.warn("disabledFeatures contains '{}', which no loaded mod registers: it has no effect.", featureId);
            }
        }
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
