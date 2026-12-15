package fr.frostbreker.frostbackport.api;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ITag;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagCollectionManager;
import net.minecraft.util.ResourceLocation;

public final class BackportTags {

    public static final class Items {
        public static final ITag.INamedTag<Item> COPPER_INGOTS = ItemTags.bind("forge:ingots/copper");
        public static final ITag.INamedTag<Item> COPPER_BLOCKS = ItemTags.bind("forge:storage_blocks/copper");
        public static final ITag.INamedTag<Item> AMETHYST_SHARDS = ItemTags.bind("forge:gems/amethyst");

        public static final ITag.INamedTag<Item> TUFF = ItemTags.bind("backport:tuff");
        public static final ITag.INamedTag<Item> DEEPSLATE = ItemTags.bind("backport:deepslate");
        public static final ITag.INamedTag<Item> MOSS_BLOCK = ItemTags.bind("backport:moss_block");
        public static final ITag.INamedTag<Item> SCULK_SENSOR = ItemTags.bind("backport:sculk_sensor");
        public static final ITag.INamedTag<Item> MANGROVE_LOGS = ItemTags.bind("backport:mangrove_logs");
        public static final ITag.INamedTag<Item> POTTERY_SHERDS = ItemTags.bind("backport:pottery_sherds");
        public static final ITag.INamedTag<Item> ARMOR_TRIM_TEMPLATES = ItemTags.bind("backport:armor_trim_templates");
        public static final ITag.INamedTag<Item> TRIAL_KEYS = ItemTags.bind("backport:trial_keys");

        private Items() {
        }
    }

    public static final class Blocks {
        public static final ITag.INamedTag<Block> TUFF = BlockTags.bind("backport:tuff");
        public static final ITag.INamedTag<Block> DEEPSLATE = BlockTags.bind("backport:deepslate");
        public static final ITag.INamedTag<Block> MOSS_BLOCK = BlockTags.bind("backport:moss_block");
        public static final ITag.INamedTag<Block> COPPER_BULBS = BlockTags.bind("backport:copper_bulbs");
        public static final ITag.INamedTag<Block> COPPER_GRATES = BlockTags.bind("backport:copper_grates");

        private Blocks() {
        }
    }

    private BackportTags() {
    }

    /**
     * Reads the tag collection bound by the tag manager as soon as tags are loaded
     * (the same source Forge's TagEmptyCondition uses). ItemTags.getAllTags() is only
     * refreshed after the whole reload, so recipe conditions would see stale tags on first load.
     */
    public static boolean hasItems(ResourceLocation tagId) {
        ITag<Item> tag = TagCollectionManager.getInstance().getItems().getTag(tagId);
        return tag != null && !tag.getValues().isEmpty();
    }

    public static boolean hasItems(ITag.INamedTag<Item> tag) {
        return hasItems(tag.getName());
    }
}
