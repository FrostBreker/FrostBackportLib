package fr.frostbreker.frostbackport;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = FrostBackportLib.MOD_ID, name = "FrostBackportLib", version = "1.0.0-1.12.2", acceptedMinecraftVersions = "[1.12.2]")
public class FrostBackportLib {
    public static final String MOD_ID = "frostbackport";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        LOGGER.info("FrostBackportLib 1.12.2 initialized!");
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
