package fr.frostbreker.frostbackport;

import fr.frostbreker.frostbackport.condition.FeatureEnabledCondition;
import fr.frostbreker.frostbackport.condition.TagPresentCondition;
import fr.frostbreker.frostbackport.api.BackportCapabilities;
import fr.frostbreker.frostbackport.client.WoodTypeClient;
import fr.frostbreker.frostbackport.config.FrostBackportConfig;
import fr.frostbreker.frostbackport.event.FeatureSpawnGate;
import fr.frostbreker.frostbackport.loot.ModLootConditions;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(FrostBackportLib.MOD_ID)
public class FrostBackportLib {
    public static final String MOD_ID = "frostbackport";
    public static final Logger LOGGER = LogManager.getLogger();

    public FrostBackportLib() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, FrostBackportConfig.SPEC, "frostbackport-common.toml");
        modEventBus.addListener(this::commonSetup);
        if (FMLEnvironment.dist == Dist.CLIENT) {
            modEventBus.addListener(WoodTypeClient::onClientSetup);
        }

        CraftingHelper.register(TagPresentCondition.Serializer.INSTANCE);
        CraftingHelper.register(FeatureEnabledCondition.Serializer.INSTANCE);

        MinecraftForge.EVENT_BUS.register(FeatureSpawnGate.class);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        warnUnknownDisabledFeatures();
        event.enqueueWork(ModLootConditions::register);
        LOGGER.info("FrostBackportLib initialized for 1.16.5");
    }

    /**
     * Logs disabledFeatures entries that no loaded mod registered (typo or missing mod),
     * since those entries cannot have any effect.
     */
    private static void warnUnknownDisabledFeatures() {
        for (String featureId : FrostBackportConfig.DISABLED_FEATURES.get()) {
            if (!BackportCapabilities.getRegisteredFeatures().contains(featureId)) {
                LOGGER.warn("disabledFeatures contains '{}', which no loaded mod registers: it has no effect.", featureId);
            }
        }
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
