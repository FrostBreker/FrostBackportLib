package fr.frostbreker.frostbackport.api;

import fr.frostbreker.frostbackport.config.FrostBackportConfig;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

/**
 * Helper for adding items to Creative tabs while respecting feature gates and tag availability.
 * Items remain registered in Minecraft registries for world safety even when hidden.
 */
public final class CreativeVisibilityHelper {
    private CreativeVisibilityHelper() {
    }

    public static boolean shouldHideUnavailable() {
        try {
            return FrostBackportConfig.HIDE_UNAVAILABLE_ITEMS_IN_CREATIVE.get();
        } catch (IllegalStateException ignored) {
            return true;
        }
    }

    public static void acceptIfFeatureEnabled(CreativeModeTab.Output output, ItemLike item, String featureId) {
        if (!shouldHideUnavailable() || BackportCapabilities.isFeatureEnabled(featureId)) {
            output.accept(item);
        }
    }

    public static void acceptIfTagPresent(CreativeModeTab.Output output, ItemLike item, TagKey<Item> requiredTag) {
        if (!shouldHideUnavailable() || BackportTags.hasItems(requiredTag)) {
            output.accept(item);
        }
    }

    public static void acceptIfAvailable(CreativeModeTab.Output output, ItemStack stack, String featureId, TagKey<Item> requiredTag) {
        if (!shouldHideUnavailable()) {
            output.accept(stack);
            return;
        }
        boolean featureOk = featureId == null || BackportCapabilities.isFeatureEnabled(featureId);
        boolean tagOk = requiredTag == null || BackportTags.hasItems(requiredTag);
        if (featureOk && tagOk) {
            output.accept(stack);
        }
    }
}
