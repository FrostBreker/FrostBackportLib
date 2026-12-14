package fr.frostbreker.frostbackport.api;

import fr.frostbreker.frostbackport.config.FrostBackportConfig;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tags.ITag;
import net.minecraft.util.IItemProvider;
import net.minecraft.util.NonNullList;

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

    public static boolean isAvailable(String featureId, ITag.INamedTag<Item> requiredTag) {
        if (!shouldHideUnavailable()) {
            return true;
        }
        boolean featureOk = featureId == null || BackportCapabilities.isFeatureEnabled(featureId);
        boolean tagOk = requiredTag == null || BackportTags.hasItems(requiredTag);
        return featureOk && tagOk;
    }

    public static void acceptIfAvailable(NonNullList<ItemStack> items, IItemProvider item, String featureId, ITag.INamedTag<Item> requiredTag) {
        if (isAvailable(featureId, requiredTag)) {
            items.add(new ItemStack(item));
        }
    }
}
