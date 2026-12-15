package fr.frostbreker.frostbackport.api;

import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

/**
 * 1.12.2 OreDictionary bridge matching the FrostBackport ecosystem tags.
 */
public final class BackportTags {
    public static final String COPPER_INGOTS = "ingotCopper";
    public static final String COPPER_BLOCKS = "blockCopper";
    public static final String AMETHYST_SHARDS = "gemAmethyst";
    public static final String TUFF = "stoneTuff";
    public static final String DEEPSLATE = "stoneDeepslate";
    public static final String MOSS_BLOCK = "blockMoss";
    public static final String POTTERY_SHERDS = "potterySherd";
    public static final String ARMOR_TRIM_TEMPLATES = "trimTemplate";
    public static final String TRIAL_KEYS = "trialKey";

    private BackportTags() {
    }

    public static boolean hasItems(String oreName) {
        return OreDictionary.doesOreNameExist(oreName) && !OreDictionary.getOres(oreName).isEmpty();
    }

    public static boolean matches(ItemStack stack, String oreName) {
        if (stack.isEmpty() || !OreDictionary.doesOreNameExist(oreName)) return false;
        int targetId = OreDictionary.getOreID(oreName);
        for (int id : OreDictionary.getOreIDs(stack)) {
            if (id == targetId) return true;
        }
        return false;
    }
}
