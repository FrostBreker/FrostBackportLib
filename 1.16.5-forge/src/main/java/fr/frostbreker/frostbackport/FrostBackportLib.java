package fr.frostbreker.frostbackport;

import fr.frostbreker.frostbackport.condition.FeatureEnabledCondition;
import fr.frostbreker.frostbackport.condition.TagPresentCondition;
import fr.frostbreker.frostbackport.config.FrostBackportConfig;
import fr.frostbreker.frostbackport.loot.ModLootConditions;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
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

        CraftingHelper.register(TagPresentCondition.Serializer.INSTANCE);
        CraftingHelper.register(FeatureEnabledCondition.Serializer.INSTANCE);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(ModLootConditions::register);
        LOGGER.info("FrostBackportLib initialized for 1.16.5");
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
