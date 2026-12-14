package ghostCrow.redeeming_quality.quality.refinement;

import ghostCrow.redeeming_quality.Redeeming_quality;

import ghostCrow.redeeming_quality.quality.ItemQuality;
import ghostCrow.redeeming_quality.quality.Quality;
import net.minecraft.core.Registry;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringUtil;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

@EventBusSubscriber(modid = "redeeming_quality")
public class RefinementItems {
    public static final ResourceKey<Registry<Refinement>> REFINEMENT_ITEMS = ResourceKey.createRegistryKey(ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "refinement_items"));



    public static final ResourceKey<Refinement> COPPER_INGOT = ResourceKey.create(
            REFINEMENT_ITEMS,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "copper_ingot")
    );
    public static final ResourceKey<Refinement> IRON_INGOT = ResourceKey.create(
            REFINEMENT_ITEMS,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "iron_ingot")
    );
    public static final ResourceKey<Refinement> GOLD_INGOT = ResourceKey.create(
            REFINEMENT_ITEMS,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "gold_ingot")
    );
    public static final ResourceKey<Refinement> NETHERITE_INGOT = ResourceKey.create(
            REFINEMENT_ITEMS,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "netherite_ingot")
    );
    public static final ResourceKey<Refinement> DIAMOND = ResourceKey.create(
            REFINEMENT_ITEMS,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "diamond")
    );
    public static final ResourceKey<Refinement> EMERALD = ResourceKey.create(
            REFINEMENT_ITEMS,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "emerald")
    );
    public static final ResourceKey<Refinement> PRISMARINE_SHARD = ResourceKey.create(
            REFINEMENT_ITEMS,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "prismarine_shard")
    );



    public static Refinement getRefinementSource(ItemStack source, Level level){
        Registry<Refinement> registry = level.registryAccess().registryOrThrow(RefinementItems.REFINEMENT_ITEMS);
        String sourceItem = source.getItem().toString();
        String name = StringUtils.substringAfter(sourceItem, ":");
        ResourceLocation id =  ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, name);
        return registry.get(id);
    }
    public static Refinement getRefinementName(String name, Level level){
        Registry<Refinement> registry = level.registryAccess().registryOrThrow(RefinementItems.REFINEMENT_ITEMS);
        ResourceLocation id =  ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, name);
        return registry.get(id);
    }

    @SubscribeEvent
    public static void registerDatapack(DataPackRegistryEvent.NewRegistry event){
        event.dataPackRegistry(REFINEMENT_ITEMS, Refinement.CODEC, Refinement.CODEC);
    }

    public static void registerRefinements(BootstrapContext<Refinement> refinement)
    {
        refinement.register(RefinementItems.COPPER_INGOT, new Refinement("Copper-Lined",
                new ItemStack(Items.COPPER_INGOT),
                List.of(Attributes.BLOCK_BREAK_SPEED),
                List.of(.05f),
                "Multiplied"
        ));
        refinement.register(RefinementItems.IRON_INGOT, new Refinement("Iron-Plated",
                new ItemStack(Items.IRON_INGOT),
                List.of(Attributes.ARMOR),
                List.of(0.5f),
                "Multiplied"
        ));
        refinement.register(RefinementItems.GOLD_INGOT, new Refinement("Golden",
                new ItemStack(Items.GOLD_INGOT),
                List.of(Attributes.ATTACK_SPEED),
                List.of(0.5f),
                "Multiplied"
        ));
        refinement.register(RefinementItems.NETHERITE_INGOT, new Refinement("Hell-Forged",
                new ItemStack(Items.NETHERITE_INGOT),
                List.of(Attributes.ATTACK_DAMAGE, Attributes.ATTACK_KNOCKBACK),
                List.of(1f, 1f),
                "Multiplied"
        ));
        refinement.register(RefinementItems.DIAMOND, new Refinement("Royal",
                new ItemStack(Items.DIAMOND),
                List.of(Attributes.ARMOR_TOUGHNESS, Attributes.ARMOR),
                List.of(2f, 3f),
                "Added"
        ));
        refinement.register(RefinementItems.EMERALD, new Refinement("Envious",
                new ItemStack(Items.EMERALD),
                List.of(Attributes.BLOCK_INTERACTION_RANGE, Attributes.ENTITY_INTERACTION_RANGE),
                List.of(2f, 2f),
                "Added"
        ));
        refinement.register(RefinementItems.PRISMARINE_SHARD, new Refinement("Aquadynamic",
                new ItemStack(Items.PRISMARINE_SHARD),
                List.of(Attributes.OXYGEN_BONUS),
                List.of(0.75f),
                "Added"
        ));


    }
}
