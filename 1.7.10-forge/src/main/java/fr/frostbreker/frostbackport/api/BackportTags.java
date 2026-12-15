package fr.frostbreker.frostbackport.api;

import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

/**
 * 1.7.10 OreDictionary bridge. Names match the 1.12.2 module so both versions share one convention.
 */
public final class BackportTags {
    public static final String COPPER_INGOTS = "ingotCopper";
    public static final String COPPER_BLOCKS = "blockCopper";
    public static final String AMETHYST_SHARDS = "gemAmethyst";
    public static final String TUFF = "stoneTuff";
    public static final String DEEPSLATE = "stoneDeepslate";
    public static final String MOSS_BLOCK = "blockMoss";
    public static final String NETHERITE_INGOTS = "ingotNetherite";
    public static final String NETHERITE_SCRAPS = "scrapNetherite";
    public static final String POTTERY_SHERDS = "potterySherd";
    public static final String ARMOR_TRIM_TEMPLATES = "trimTemplate";
    public static final String TRIAL_KEYS = "trialKey";

    /** @deprecated use {@link #ARMOR_TRIM_TEMPLATES} (same value, name shared with 1.12.2). */
    @Deprecated
    public static final String TRIM_TEMPLATES = ARMOR_TRIM_TEMPLATES;

    private BackportTags() {}

    /**
     * Returns true when the ore name exists and has at least one entry.
     * Does not create the ore name as a side effect.
     */
    public static boolean hasItems(String oreName) {
        return OreDictionary.doesOreNameExist(oreName) && !OreDictionary.getOres(oreName).isEmpty();
    }

    /** @deprecated use {@link #hasItems(String)} (same behavior, name shared with 1.12.2). */
    @Deprecated
    public static boolean hasAny(String oreName) {
        return hasItems(oreName);
    }

    public static boolean matches(ItemStack stack, String oreName) {
        if (stack == null || stack.getItem() == null || !OreDictionary.doesOreNameExist(oreName)) return false;
        int targetId = OreDictionary.getOreID(oreName);
        for (int id : OreDictionary.getOreIDs(stack)) {
            if (id == targetId) return true;
        }
        return false;
    }
}
