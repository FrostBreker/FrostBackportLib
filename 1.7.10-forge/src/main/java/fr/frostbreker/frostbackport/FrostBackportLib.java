package fr.frostbreker.frostbackport;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import fr.frostbreker.frostbackport.config.FrostBackportConfig;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = FrostBackportLib.MOD_ID, name = "FrostBackportLib", version = "1.0.0-1.7.10", acceptedMinecraftVersions = "[1.7.10]")
public class FrostBackportLib {
    public static final String MOD_ID = "frostbackport";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        FrostBackportConfig.load(event.getSuggestedConfigurationFile());
        LOGGER.info("FrostBackportLib 1.0.0-1.7.10 initialized!");
    }
}
