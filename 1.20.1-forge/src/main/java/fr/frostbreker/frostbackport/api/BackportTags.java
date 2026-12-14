package fr.frostbreker.frostbackport.api;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.tags.ITagManager;

/**
 * Canonical cross-version tags shared across all FrostBackport mods and compatible with 3rd-party mods.
 */
public final class BackportTags {

    public static final class Items {
        // Standard Forge / cross-mod resource tags
        public static final TagKey<Item> COPPER_INGOTS = forgeItem("ingots/copper");
        public static final TagKey<Item> COPPER_BLOCKS = forgeItem("storage_blocks/copper");
        public static final TagKey<Item> AMETHYST_SHARDS = forgeItem("gems/amethyst");

        // Canonical backport tags (populated by vanilla in newer MC or by FrostBackport/3rd-party mods in older MC)
        public static final TagKey<Item> TUFF = backportItem("tuff");
        public static final TagKey<Item> DEEPSLATE = backportItem("deepslate");
        public static final TagKey<Item> MOSS_BLOCK = backportItem("moss_block");
        public static final TagKey<Item> SCULK_SENSOR = backportItem("sculk_sensor");
        public static final TagKey<Item> MANGROVE_LOGS = backportItem("mangrove_logs");
        public static final TagKey<Item> POTTERY_SHERDS = backportItem("pottery_sherds");
        public static final TagKey<Item> ARMOR_TRIM_TEMPLATES = backportItem("armor_trim_templates");
        public static final TagKey<Item> TRIAL_KEYS = backportItem("trial_keys");

        private Items() {
        }
    }

    public static final class Blocks {
        public static final TagKey<Block> TUFF = backportBlock("tuff");
        public static final TagKey<Block> DEEPSLATE = backportBlock("deepslate");
        public static final TagKey<Block> MOSS_BLOCK = backportBlock("moss_block");
        public static final TagKey<Block> COPPER_BULBS = backportBlock("copper_bulbs");
        public static final TagKey<Block> COPPER_GRATES = backportBlock("copper_grates");

        private Blocks() {
        }
    }

    private BackportTags() {
    }

    public static TagKey<Item> forgeItem(String path) {
        return TagKey.create(Registries.ITEM, new ResourceLocation("forge", path));
    }

    public static TagKey<Item> backportItem(String path) {
        return TagKey.create(Registries.ITEM, new ResourceLocation("backport", path));
    }

    public static TagKey<Block> backportBlock(String path) {
        return TagKey.create(Registries.BLOCK, new ResourceLocation("backport", path));
    }

    /**
     * Checks whether a given item tag currently resolves to at least one item during recipe loading.
     */
    public static boolean isItemTagPresent(TagKey<Item> tag, ICondition.IContext context) {
        return !context.getTag(tag).isEmpty();
    }

    /**
     * Checks whether a given item tag currently contains at least one registered item at runtime.
     */
    public static boolean hasItems(TagKey<Item> tag) {
        ITagManager<Item> manager = ForgeRegistries.ITEMS.tags();
        return manager != null && manager.isKnownTagName(tag) && !manager.getTag(tag).isEmpty();
    }
}
