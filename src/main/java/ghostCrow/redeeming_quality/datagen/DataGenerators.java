package ghostCrow.redeeming_quality.datagen;

import ghostCrow.redeeming_quality.Redeeming_quality;
import ghostCrow.redeeming_quality.quality.ItemQuality;
import ghostCrow.redeeming_quality.quality.Quality;
import ghostCrow.redeeming_quality.quality.refinement.RefinementItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.DataPackRegistriesHooks;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = Redeeming_quality.MODID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event)
    {

        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFile = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookProvider = event.getLookupProvider();
        BlockTagsProvider blocktag = new ModBlockTagProvider(output, lookProvider,existingFile);


        RegistrySetBuilder qualityBuilder = new RegistrySetBuilder()
                .add(ItemQuality.QUALITIES, ItemQuality::registerQualities)
                .add(RefinementItems.REFINEMENT_ITEMS, RefinementItems::registerRefinements)
                .add(ItemQuality.ABILITIES, ItemQuality::registerAbilities);
        generator.addProvider(
                event.includeServer(),new DatapackBuiltinEntriesProvider(
                        output,
                        lookProvider,
                        qualityBuilder,
                        Set.of(Redeeming_quality.MODID)
                )
        );


//        generator.addProvider(event.includeServer(), new LootTableProvider(output, Collections.emptySet(),
//                List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK)), lookProvider));

          generator.addProvider(event.includeClient(), new ModItemModelProvider(output, existingFile));
//        generator.addProvider(event.includeClient(), new ModBlockStateProvider(output, existingFile));
          generator.addProvider(event.includeServer(), blocktag);

          generator.addProvider(event.includeServer(), new ModItemTagProvider(output,lookProvider,blocktag.contentsGetter(),existingFile));

         generator.addProvider(event.includeServer(), new ModRecipeProvider(output,lookProvider));
         generator.addProvider(event.includeServer(), new RQGlobalLootModifierProvider(output,lookProvider));
    }
}
