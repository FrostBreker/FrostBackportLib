package fr.frostbreker.frostbackport.api;

import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

public final class BackportTags {
    public static final String COPPER_INGOTS = "ingotCopper";
    public static final String AMETHYST_SHARDS = "gemAmethyst";
    public static final String NETHERITE_INGOTS = "ingotNetherite";
    public static final String NETHERITE_SCRAPS = "scrapNetherite";
    public static final String POTTERY_SHERDS = "potterySherd";
    public static final String TRIM_TEMPLATES = "trimTemplate";

    private BackportTags() {}

    public static boolean hasAny(String oreName) {
        return !OreDictionary.getOres(oreName).isEmpty();
    }

    public static boolean matches(ItemStack stack, String oreName) {
        if (stack == null || stack.getItem() == null) return false;
        int targetId = OreDictionary.getOreID(oreName);
        for (int id : OreDictionary.getOreIDs(stack)) {
            if (id == targetId) return true;
        }
        return false;
    }
}
