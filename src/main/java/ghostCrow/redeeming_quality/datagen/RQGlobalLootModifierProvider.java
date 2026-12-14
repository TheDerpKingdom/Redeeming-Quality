package ghostCrow.redeeming_quality.datagen;

import ghostCrow.redeeming_quality.Redeeming_quality;
import ghostCrow.redeeming_quality.item.RQItems;
import ghostCrow.redeeming_quality.loot.AddItemModifier;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

import java.util.concurrent.CompletableFuture;

public class RQGlobalLootModifierProvider extends GlobalLootModifierProvider {
    public RQGlobalLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, Redeeming_quality.MODID);
    }

    @Override
    protected void start()
    {

        //Dirt Covered Item


        this.add("dirt_covered_item_in_trail_ruins", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("archaeology/trail_ruins_common")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.43f).build()}, RQItems.DIRT_COVERED_ITEM.get())
        );
        this.add("dirt_covered_item_in_spawn_chest", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("chests/spawn_bonus_chest")
                                ).build()}, RQItems.DIRT_COVERED_ITEM.get())
        );
        this.add("dirt_covered_item_in_cartographer_house", new AddItemModifier(
                        new LootItemCondition[]
                                {
                                        new  LootTableIdCondition.Builder(
                                                ResourceLocation.withDefaultNamespace("chests/village/village_cartographer")
                                        ).build(),
                                        LootItemRandomChanceCondition.randomChance(0.15f).build()}, RQItems.DIRT_COVERED_ITEM.get())
        );
        this.add("dirt_covered_item_in_pillager_outpost", new AddItemModifier(
                        new LootItemCondition[]
                                {
                                        new  LootTableIdCondition.Builder(
                                                ResourceLocation.withDefaultNamespace("chests/pillager_outpost")
                                        ).build(),
                                        LootItemRandomChanceCondition.randomChance(0.25f).build()}, RQItems.DIRT_COVERED_ITEM.get())
        );
        this.add("dirt_covered_item_in_ground", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("gameplay/sniffer_digging")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.05f).build()}, RQItems.DIRT_COVERED_ITEM.get())
        );


        //Cracked Geode


        this.add("crack_geode_in_mineshaft", new AddItemModifier(
                        new LootItemCondition[]
                                {
                                        new  LootTableIdCondition.Builder(
                                                ResourceLocation.withDefaultNamespace("chests/abandoned_mineshaft")
                                        ).build(),
                                        LootItemRandomChanceCondition.randomChance(0.5f).build()}, RQItems.CRACKED_GEODE.get())
        );
        this.add("crack_geode_in_trial_chamber", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("chests/trial_chamber/reward_rare")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.25f).build()}, RQItems.CRACKED_GEODE.get())
        );
        this.add("crack_geode_in_jungle_temple", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("chests/jungle_temple")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.15f).build()}, RQItems.CRACKED_GEODE.get())
        );
        this.add("crack_geode_in_simple_dungeon", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("chests/simple_dungeon")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.15f).build()}, RQItems.CRACKED_GEODE.get())
        );

        //Frozen Item

        this.add("frozen_item_in_igloo", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("chests/igloo_chest")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.25f).build()}, RQItems.FROZEN_ITEM.get())
        );
        this.add("frozen_item_in_ancient_icebox", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("chests/ancient_city_ice_box")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.35f).build()}, RQItems.FROZEN_ITEM.get())
        );


        //Fossilized Item


        this.add("fossilized_item_in_desert_pyramid_sand", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("chests/desert_pyramid")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.25f).build()}, RQItems.FOSSILIZED_ITEM.get())
        );
        this.add("fossilized_item_in_desert_pyramid_chest", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("archaeology/desert_pyramid")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.25f).build()}, RQItems.FOSSILIZED_ITEM.get())
        );


        //Ocean Crate


        this.add("ocean_crate_in_buried_treasure", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("chests/buried_treasure")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.35f).build()}, RQItems.OCEAN_CRATE.get())
        );
        this.add("ocean_crate_in_underwater_ruins_big", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("chests/underwater_ruins_big")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.25f).build()}, RQItems.OCEAN_CRATE.get())
        );
        this.add("ocean_crate_in_underwater_ruins_small", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("chests/underwater_ruins_small")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.05f).build()}, RQItems.OCEAN_CRATE.get())
        );
        this.add("ocean_crate_in_shipwreck", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("chests/shipwreck_treasure")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.15f).build()}, RQItems.OCEAN_CRATE.get())
        );
        this.add("ocean_crate_in_sea", new AddItemModifier(
                new LootItemCondition[]
                        {
                                new  LootTableIdCondition.Builder(
                                        ResourceLocation.withDefaultNamespace("gameplay/fishing/treasure")
                                ).build(),
                                LootItemRandomChanceCondition.randomChance(0.10f).build()}, RQItems.OCEAN_CRATE.get())
        );
    }
}
