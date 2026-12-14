package fr.frostbreker.frostbackport;

import com.mojang.logging.LogUtils;
import fr.frostbreker.frostbackport.condition.FeatureEnabledCondition;
import fr.frostbreker.frostbackport.condition.TagPresentCondition;
import fr.frostbreker.frostbackport.config.FrostBackportConfig;
import fr.frostbreker.frostbackport.loot.ModLootConditions;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(FrostBackportLib.MOD_ID)
public class FrostBackportLib {
    public static final String MOD_ID = "frostbackport";
    public static final Logger LOGGER = LogUtils.getLogger();

    public FrostBackportLib() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, FrostBackportConfig.SPEC, "frostbackport-common.toml");
        ModLootConditions.register(modEventBus);
        modEventBus.addListener(this::commonSetup);

        CraftingHelper.register(TagPresentCondition.Serializer.INSTANCE);
        CraftingHelper.register(FeatureEnabledCondition.Serializer.INSTANCE);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("FrostBackportLib initialized (synergies={}, hideUnavailable={})",
                FrostBackportConfig.ENABLE_CROSS_MOD_SYNERGIES.get(),
                FrostBackportConfig.HIDE_UNAVAILABLE_ITEMS_IN_CREATIVE.get());
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
