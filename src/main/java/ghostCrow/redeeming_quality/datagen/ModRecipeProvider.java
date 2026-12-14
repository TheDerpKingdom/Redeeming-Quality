package ghostCrow.redeeming_quality.datagen;

import ghostCrow.redeeming_quality.block.RQBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
        super(output, lookup);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipe)
    {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, RQBlocks.EXAMINER_TABLE.get())
                .pattern("CCC")
                .pattern("CWC")
                .pattern("CWC")
                .define('W', ItemTags.PLANKS) // USE '  ' instead of "  "
                .define('C', Items.COPPER_INGOT)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT))
                .save(recipe); //.save(recipe, "ID")
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, RQBlocks.TINKERS_TABLE.get())
                .pattern("GG")
                .pattern("WW")
                .pattern("WW")
                .define('W', ItemTags.PLANKS) // USE '  ' instead of "  "
                .define('G', Items.GOLD_INGOT)
                .unlockedBy("has_gold", has(Items.GOLD_INGOT))
                .save(recipe); //.save(recipe, "ID")

    }
}
