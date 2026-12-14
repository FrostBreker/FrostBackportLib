package fr.frostbreker.frostbackport.api;

import fr.frostbreker.frostbackport.config.FrostBackportConfig;
import net.minecraft.core.NonNullList;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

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

    public static boolean isAvailable(String featureId, TagKey<Item> requiredTag) {
        if (!shouldHideUnavailable()) {
            return true;
        }
        boolean featureOk = featureId == null || BackportCapabilities.isFeatureEnabled(featureId);
        boolean tagOk = requiredTag == null || BackportTags.hasItems(requiredTag);
        return featureOk && tagOk;
    }

    public static void acceptIfAvailable(NonNullList<ItemStack> items, ItemLike item, String featureId, TagKey<Item> requiredTag) {
        if (isAvailable(featureId, requiredTag)) {
            items.add(new ItemStack(item));
        }
    }
}
