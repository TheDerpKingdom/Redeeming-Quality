package ghostCrow.redeeming_quality.quality;


import ghostCrow.redeeming_quality.Redeeming_quality;
import ghostCrow.redeeming_quality.quality.ability.QualityAbility;
import net.minecraft.core.Registry;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;

import java.util.List;

@EventBusSubscriber(modid = "redeeming_quality")
public class ItemQuality{
    public static final ResourceKey<Registry<Quality>> QUALITIES = ResourceKey.createRegistryKey(ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "quality"));
    public static final ResourceKey<Registry<QualityAbility>> ABILITIES = ResourceKey.createRegistryKey(ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID,"ability"));

    // Quality JSON File Creator
        // Dirt-Covered Item
    public static final ResourceKey<Quality> SEEDLING = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "seedling")
    );
    public static final ResourceKey<Quality> GROWING = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "growing")
    );
    public static final ResourceKey<Quality> ROOTED = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "rooted")
    );
    public static final ResourceKey<Quality> LIVING = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "living")
    );

        //Cracking Geode
    public static final ResourceKey<Quality> ROUGH = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "rough")
    );
    public static final ResourceKey<Quality> CUT = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "cut")
    );
    public static final ResourceKey<Quality> GEOMETRIC = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "geometric")
    );
    public static final ResourceKey<Quality> BRILLIANT = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "brilliant")
    );

        //Frozen Ice
    public static final ResourceKey<Quality> FROSTBITTEN = ResourceKey.create(
                QUALITIES,
                ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "frostbitten")
    );
    public static final ResourceKey<Quality> ICY = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "icy")
    );
    public static final ResourceKey<Quality> CRYOGENIC = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "cryogenic")
    );
    public static final ResourceKey<Quality> GLACIAL = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "glacial")
    );

        //Fossilized Item
    public static final ResourceKey<Quality> RUSTY = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "rusty")
    );
    public static final ResourceKey<Quality> ANCIENT = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "ancient")
    );
    public static final ResourceKey<Quality> HALLOWED = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "hallowed")
    );
    public static final ResourceKey<Quality> PREHISTORIC = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "prehistoric")
    );

        //Ocean Create
    public static final ResourceKey<Quality> SOAKING = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "soaking")
    );
    public static final ResourceKey<Quality> OCEANIC = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "oceanic")
    );
    public static final ResourceKey<Quality> AQUATIC = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "aquatic")
    );
    public static final ResourceKey<Quality> ATLANTIC = ResourceKey.create(
            QUALITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "atlantic")
    );

    // Ability JSON File Creator
    public static final ResourceKey<QualityAbility> LIVING_WOOD = ResourceKey.create(
            ABILITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "living_wood")
    );
    public static final ResourceKey<QualityAbility> ROOTS = ResourceKey.create(
            ABILITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "roots")
    );
    public static final ResourceKey<QualityAbility> PRECISION = ResourceKey.create(
            ABILITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "precision")
    );
    public static final ResourceKey<QualityAbility> CRYSTALIZED = ResourceKey.create(
            ABILITIES,
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "crystalized")
    );

    // Lookup and Adder
    public static Quality getQuality(String name, Level level){
        Registry<Quality> registry = level.registryAccess().registryOrThrow(ItemQuality.QUALITIES);
        ResourceLocation id =  ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, name);
        return registry.get(id);
    }

    public static QualityAbility getAbility(String name, Level level)
    {
        Registry<QualityAbility> registry = level.registryAccess().registryOrThrow(ItemQuality.ABILITIES);
        ResourceLocation id =  ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, name);
        return registry.get(id);
    }

    // Quality Register
    @SubscribeEvent
    public static void registerDatapack(DataPackRegistryEvent.NewRegistry event){
        event.dataPackRegistry(QUALITIES, Quality.CODEC, Quality.CODEC);
        event.dataPackRegistry(ABILITIES, QualityAbility.CODEC, QualityAbility.CODEC);
    }

    public static void registerQualities(BootstrapContext<Quality> quality)
    {
        // Dirt-Covered
        quality.register(ItemQuality.SEEDLING, new Quality("Seedling",0,3,
                List.of(Attributes.ATTACK_SPEED),
                0.05f,
                List.of(Attributes.BLOCK_BREAK_SPEED),
                0.05f,
                List.of(Attributes.MOVEMENT_SPEED),
                0.05f,
                List.of(Attributes.ATTACK_SPEED),
                0.05f,
                ""));
        quality.register(ItemQuality.GROWING, new Quality("Growing", 4,8,
                List.of(Attributes.ATTACK_SPEED),
                0.15f,
                List.of(Attributes.BLOCK_BREAK_SPEED),
                0.15f,
                List.of(Attributes.MOVEMENT_SPEED),
                0.15f,
                List.of(Attributes.ATTACK_SPEED),
                0.15f,
                ""));
        quality.register(ItemQuality.ROOTED, new Quality("Rooted", 9,12,
                List.of(Attributes.ATTACK_SPEED, Attributes.MOVEMENT_SPEED),
                0.25f,
                List.of(Attributes.BLOCK_BREAK_SPEED, Attributes.MINING_EFFICIENCY),
                0.25f,
                List.of(Attributes.MOVEMENT_SPEED, Attributes.SAFE_FALL_DISTANCE),
                0.25f,
                List.of(Attributes.ATTACK_SPEED, Attributes.MOVEMENT_SPEED),
                0.25f,
                "roots"));
        quality.register(ItemQuality.LIVING, new Quality("Living", 13, 20,
                List.of(Attributes.ATTACK_SPEED, Attributes.MOVEMENT_SPEED),
                0.50f,
                List.of(Attributes.BLOCK_BREAK_SPEED, Attributes.MINING_EFFICIENCY),
                0.50f,
                List.of(Attributes.MOVEMENT_SPEED, Attributes.SAFE_FALL_DISTANCE),
                0.50f,
                List.of(Attributes.ATTACK_SPEED, Attributes.MOVEMENT_SPEED),
                0.50f,
                "living_wood"));

        //Cracked Geode
        quality.register(ItemQuality.ROUGH, new Quality("Rough", 0, 3,
                List.of(Attributes.ATTACK_DAMAGE),
                0.15f,
                List.of(Attributes.BLOCK_INTERACTION_RANGE),
                0.15f,
                List.of(Attributes.ARMOR),
                0.15f,
                List.of(Attributes.ATTACK_DAMAGE),
                0.15f,
                ""));
        quality.register(ItemQuality.CUT, new Quality("Cut", 4, 8,
                List.of(Attributes.ATTACK_DAMAGE),
                0.3f,
                List.of(Attributes.BLOCK_INTERACTION_RANGE),
                0.3f,
                List.of(Attributes.ARMOR),
                0.3f,
                List.of(Attributes.ATTACK_DAMAGE),
                0.3f,
                ""));
        quality.register(ItemQuality.GEOMETRIC, new Quality("Geometric", 9, 12,
                List.of(Attributes.ATTACK_DAMAGE, Attributes.ENTITY_INTERACTION_RANGE),
                0.45f,
                List.of(Attributes.BLOCK_INTERACTION_RANGE, Attributes.SAFE_FALL_DISTANCE),
                0.45f,
                List.of(Attributes.ARMOR, Attributes.ARMOR_TOUGHNESS),
                0.45f,
                List.of(Attributes.ATTACK_DAMAGE, Attributes.ENTITY_INTERACTION_RANGE),
                0.45f,
                "precision"));
        quality.register(ItemQuality.BRILLIANT, new Quality("Brilliant", 13, 20,
                List.of(Attributes.ATTACK_DAMAGE, Attributes.ENTITY_INTERACTION_RANGE),
                0.75f,
                List.of(Attributes.BLOCK_INTERACTION_RANGE, Attributes.SAFE_FALL_DISTANCE),
                0.75f,
                List.of(Attributes.ARMOR, Attributes.ARMOR_TOUGHNESS),
                0.75f,
                List.of(Attributes.ATTACK_DAMAGE, Attributes.ENTITY_INTERACTION_RANGE),
                0.75f,
                "crystalized"));
        //Frozen
        quality.register(ItemQuality.FROSTBITTEN, new Quality("Frostbitten", 0, 3,
                List.of(Attributes.ARMOR_TOUGHNESS),
                0.15f,
                List.of(Attributes.LUCK),
                0.15f,
                List.of(Attributes.GRAVITY),
                -0.15f,
                List.of(Attributes.ARMOR_TOUGHNESS),
                0.15f,
                ""));
        quality.register(ItemQuality.ICY, new Quality("Icy", 4, 8,
                List.of(Attributes.ARMOR_TOUGHNESS),
                0.3f,
                List.of(Attributes.LUCK),
                0.3f,
                List.of(Attributes.GRAVITY),
                -0.3f,
                List.of(Attributes.ARMOR_TOUGHNESS),
                0.3f,
                ""));
        quality.register(ItemQuality.CRYOGENIC, new Quality("Cryogenic", 9, 12,
                List.of(Attributes.ARMOR_TOUGHNESS, Attributes.ARMOR),
                0.45f,
                List.of(Attributes.LUCK, Attributes.BLOCK_BREAK_SPEED),
                0.45f,
                List.of(Attributes.GRAVITY, Attributes.FALL_DAMAGE_MULTIPLIER),
                -0.45f,
                List.of(Attributes.ARMOR_TOUGHNESS, Attributes.ARMOR),
                0.45f,
                ""));
        quality.register(ItemQuality.GLACIAL, new Quality("Glacial", 13, 20,
                List.of(Attributes.ARMOR_TOUGHNESS, Attributes.ARMOR),
                0.75f,
                List.of(Attributes.LUCK, Attributes.BLOCK_BREAK_SPEED),
                0.75f,
                List.of(Attributes.GRAVITY, Attributes.FALL_DAMAGE_MULTIPLIER),
                -0.75f,
                List.of(Attributes.ARMOR_TOUGHNESS, Attributes.ARMOR),
                0.75f,
                ""));
        //Fossilized
        quality.register(ItemQuality.RUSTY, new Quality("Rusty", 0, 3,
                List.of(Attributes.SWEEPING_DAMAGE_RATIO),
                0.15f,
                List.of(Attributes.SAFE_FALL_DISTANCE),
                0.15f,
                List.of(Attributes.SNEAKING_SPEED),
                0.15f,
                List.of(Attributes.ATTACK_DAMAGE),
                0.15f,
                ""));
        quality.register(ItemQuality.ANCIENT, new Quality("Ancient", 4, 8,
                List.of(Attributes.SWEEPING_DAMAGE_RATIO),
                0.3f,
                List.of(Attributes.SAFE_FALL_DISTANCE),
                0.3f,
                List.of(Attributes.SNEAKING_SPEED),
                0.3f,
                List.of(Attributes.ATTACK_DAMAGE),
                0.3f,
                ""));
        quality.register(ItemQuality.HALLOWED, new Quality("Hallowed", 9, 12,
                List.of(Attributes.SWEEPING_DAMAGE_RATIO, Attributes.ENTITY_INTERACTION_RANGE),
                0.45f,
                List.of(Attributes.SAFE_FALL_DISTANCE, Attributes.LUCK),
                0.45f,
                List.of(Attributes.SNEAKING_SPEED, Attributes.STEP_HEIGHT),
                0.45f,
                List.of(Attributes.ATTACK_DAMAGE, Attributes.LUCK),
                0.45f,
                ""));
        quality.register(ItemQuality.PREHISTORIC, new Quality("Prehistoric", 13, 20,
                List.of(Attributes.SWEEPING_DAMAGE_RATIO, Attributes.ENTITY_INTERACTION_RANGE),
                0.75f,
                List.of(Attributes.SAFE_FALL_DISTANCE, Attributes.LUCK),
                0.75f,
                List.of(Attributes.SNEAKING_SPEED, Attributes.STEP_HEIGHT),
                0.75f,
                List.of(Attributes.ATTACK_DAMAGE, Attributes.LUCK),
                0.75f,
                ""));
        //Ocean
        quality.register(ItemQuality.SOAKING, new Quality("Soaking", 0, 3,
                List.of(Attributes.ATTACK_SPEED),
                0.15f,
                List.of(Attributes.SUBMERGED_MINING_SPEED),
                0.15f,
                List.of(Attributes.WATER_MOVEMENT_EFFICIENCY),
                0.15f,
                List.of(Attributes.ATTACK_SPEED),
                0.15f,
                ""));
        quality.register(ItemQuality.OCEANIC, new Quality("Oceanic", 4, 8,
                List.of(Attributes.ATTACK_SPEED),
                0.3f,
                List.of(Attributes.SUBMERGED_MINING_SPEED),
                0.3f,
                List.of(Attributes.WATER_MOVEMENT_EFFICIENCY),
                0.3f,
                List.of(Attributes.ATTACK_SPEED),
                0.3f,
                ""));
        quality.register(ItemQuality.AQUATIC, new Quality("Aquatic", 9, 12,
                List.of(Attributes.ATTACK_SPEED, Attributes.SWEEPING_DAMAGE_RATIO),
                0.45f,
                List.of(Attributes.SUBMERGED_MINING_SPEED, Attributes.WATER_MOVEMENT_EFFICIENCY),
                0.45f,
                List.of(Attributes.WATER_MOVEMENT_EFFICIENCY, Attributes.OXYGEN_BONUS),
                0.45f,
                List.of(Attributes.ATTACK_SPEED, Attributes.SWEEPING_DAMAGE_RATIO),
                0.45f,
                ""));
        quality.register(ItemQuality.ATLANTIC, new Quality("Alantic", 13, 20,
                List.of(Attributes.ATTACK_SPEED, Attributes.SWEEPING_DAMAGE_RATIO),
                0.75f,
                List.of(Attributes.SUBMERGED_MINING_SPEED, Attributes.WATER_MOVEMENT_EFFICIENCY),
                0.75f,
                List.of(Attributes.WATER_MOVEMENT_EFFICIENCY, Attributes.OXYGEN_BONUS),
                0.75f,
                List.of(Attributes.ATTACK_SPEED, Attributes.SWEEPING_DAMAGE_RATIO),
                0.75f,
                ""));
    }

    public static void registerAbilities(BootstrapContext<QualityAbility> ability)
    {
        ability.register(ItemQuality.LIVING_WOOD,
                new QualityAbility("Living Wood", "OnBlockBreak")
        );
        ability.register(ItemQuality.ROOTS,
                new QualityAbility("Roots", "OnBlockBreak")
        );
        ability.register(ItemQuality.PRECISION,
                new QualityAbility("Precision", "OnBlockBreak")
        );
        ability.register(ItemQuality.CRYSTALIZED,
                new QualityAbility("Crystalized", "OnAttacked")
        );
    }
}
