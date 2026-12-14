package ghostCrow.redeeming_quality.datagen;

import ghostCrow.redeeming_quality.Redeeming_quality;
import ghostCrow.redeeming_quality.util.ModTag;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output,
                              CompletableFuture<HolderLookup.Provider> lookup,
                              CompletableFuture<TagLookup<Block>> blockTag, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookup, blockTag, Redeeming_quality.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTag.Items.WEAPONS)
                .addTag(ItemTags.SWORDS);
        tag(ModTag.Items.TOOLS)
                .addTag(ItemTags.PICKAXES)
                .addTag(ItemTags.AXES)
                .addTag(ItemTags.SHOVELS)
                .addTag(ItemTags.HOES);
        tag(ModTag.Items.ARMOR)
                .addTag(ItemTags.HEAD_ARMOR)
                .addTag(ItemTags.CHEST_ARMOR)
                .addTag(ItemTags.LEG_ARMOR)
                .addTag(ItemTags.FOOT_ARMOR);
        tag(ModTag.Items.REFINABLE)
                .addTag(ModTag.Items.WEAPONS)
                .addTag(ModTag.Items.TOOLS)
                .addTag(ModTag.Items.ARMOR);
    }

}
