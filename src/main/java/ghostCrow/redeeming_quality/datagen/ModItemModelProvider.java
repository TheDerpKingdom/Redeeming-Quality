package ghostCrow.redeeming_quality.datagen;

import ghostCrow.redeeming_quality.Redeeming_quality;
import ghostCrow.redeeming_quality.item.RQItems;
import ghostCrow.redeeming_quality.item.forgotten_items.ForgottenItem;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Redeeming_quality.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(RQItems.DIRT_COVERED_ITEM.get());
        basicItem(RQItems.CRACKED_GEODE.get());
        basicItem(RQItems.FROZEN_ITEM.get());
        basicItem(RQItems.FOSSILIZED_ITEM.get());
        basicItem(RQItems.OCEAN_CRATE.get());
    }
}
