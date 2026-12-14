package fr.frostbreker.frostbackport.api;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.tags.ITagManager;

public final class BackportTags {

    public static final class Items {
        public static final TagKey<Item> COPPER_INGOTS = forgeItem("ingots/copper");
        public static final TagKey<Item> COPPER_BLOCKS = forgeItem("storage_blocks/copper");
        public static final TagKey<Item> AMETHYST_SHARDS = forgeItem("gems/amethyst");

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
        return TagKey.create(Registry.ITEM_REGISTRY, new ResourceLocation("forge", path));
    }

    public static TagKey<Item> backportItem(String path) {
        return TagKey.create(Registry.ITEM_REGISTRY, new ResourceLocation("backport", path));
    }

    public static TagKey<Block> backportBlock(String path) {
        return TagKey.create(Registry.BLOCK_REGISTRY, new ResourceLocation("backport", path));
    }

    public static boolean hasItems(TagKey<Item> tag) {
        ITagManager<Item> manager = ForgeRegistries.ITEMS.tags();
        return manager != null && manager.isKnownTagName(tag) && !manager.getTag(tag).isEmpty();
    }
}
