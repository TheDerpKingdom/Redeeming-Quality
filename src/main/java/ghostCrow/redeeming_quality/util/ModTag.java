package ghostCrow.redeeming_quality.util;

import ghostCrow.redeeming_quality.Redeeming_quality;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTag {
    public static class Blocks {
        private  static TagKey<Block> createTag(String name){
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, name));
        }

        public static final TagKey<Block> EXAMPLE_BLOCK_TAG = createTag("example_block_tag");

    }

    public static class Items {
        public static final TagKey<Item> WEAPONS = createTag("weapons");
        public static final TagKey<Item> TOOLS = createTag("tools");
        public static final TagKey<Item> ARMOR = createTag("armor");
        public static final TagKey<Item> REFINABLE = createTag("refinable");

        private  static TagKey<Item> createTag(String name){
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, name));
        }


    }

}
