package fr.frostbreker.frostbackport.condition;

import com.google.gson.JsonObject;
import fr.frostbreker.frostbackport.FrostBackportLib;
import fr.frostbreker.frostbackport.api.BackportCapabilities;
import fr.frostbreker.frostbackport.api.BackportTags;
import fr.frostbreker.frostbackport.config.FrostBackportConfig;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.common.crafting.conditions.IConditionSerializer;

public final class TagPresentCondition implements ICondition {
    public static final ResourceLocation ID = FrostBackportLib.id("tag_present");

    private final ResourceLocation tagId;
    private final boolean invert;

    public TagPresentCondition(ResourceLocation tagId, boolean invert) {
        this.tagId = tagId;
        this.invert = invert;
    }

    @Override
    public ResourceLocation getID() {
        return ID;
    }

    private boolean evaluate(boolean present) {
        boolean forceFallback = false;
        try {
            forceFallback = FrostBackportConfig.FORCE_FALLBACK_RECIPES.get();
        } catch (IllegalStateException ignored) {
        }
        if (invert && forceFallback) {
            return true;
        }
        if (!BackportCapabilities.areSynergiesEnabled()) {
            return invert;
        }
        return invert ? !present : present;
    }

    @Override
    public boolean test() {
        TagKey<Item> tagKey = TagKey.create(Registry.ITEM_REGISTRY, tagId);
        return evaluate(BackportTags.hasItems(tagKey));
    }

    @Override
    public boolean test(IContext context) {
        TagKey<Item> tagKey = TagKey.create(Registry.ITEM_REGISTRY, tagId);
        return evaluate(!context.getTag(tagKey).getValues().isEmpty());
    }

    public static final class Serializer implements IConditionSerializer<TagPresentCondition> {
        public static final Serializer INSTANCE = new Serializer();

        @Override
        public void write(JsonObject json, TagPresentCondition value) {
            json.addProperty("tag", value.tagId.toString());
            if (value.invert) {
                json.addProperty("invert", true);
            }
        }

        @Override
        public TagPresentCondition read(JsonObject json) {
            ResourceLocation tag = new ResourceLocation(GsonHelper.getAsString(json, "tag"));
            boolean invert = GsonHelper.getAsBoolean(json, "invert", false);
            return new TagPresentCondition(tag, invert);
        }

        @Override
        public ResourceLocation getID() {
            return ID;
        }
    }
}
