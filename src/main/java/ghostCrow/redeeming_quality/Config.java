package ghostCrow.redeeming_quality;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
@EventBusSubscriber(modid = Redeeming_quality.MODID)
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.ConfigValue<Boolean> UNBREAKABLE_RADIANT = BUILDER.comment("Determines if Radiant Quality items are unbreakable")
            .define("UnbreakableRadiant", true);
    private static final ModConfigSpec.ConfigValue<Integer> QUALITY_DURABILITY_SCALE =
            BUILDER.comment("Determines how much durability is gained per Quality Level. " +
                            "Low Quality: base * (durabiliyScale * 1)" +
                            "Medium Quality: base * (durabiliyScale * 2)" +
                            "High Quality: base * (durabiliyScale * 3)" +
                            "Radiant Quality: base * (durabilityScale * 4)")
            .define("QualityDurability", 2);


    // a list of strings that are treated as resource locations for items
    private static final ModConfigSpec.ConfigValue<List<? extends String>> EARLY_GAME_ITEMS = BUILDER.comment("Items that can be discovered from Dirt Covered Item")
            .defineListAllowEmpty("EarlyGameItems",
                    List.of("minecraft:wooden_sword",
                            "minecraft:wooden_pickaxe", "minecraft:wooden_axe",
                            "minecraft:wooden_shovel", "minecraft:wooden_hoe",
                            "minecraft:stone_sword",
                            "minecraft:stone_pickaxe","minecraft:stone_axe",
                            "minecraft:stone_shovel","minecraft:stone_hoe",
                            "minecraft:leather_helmet","minecraft:leather_chestplate",
                            "minecraft:leather_leggings","minecraft:leather_boots"
                            ), Config::validateItemName);
    private static final ModConfigSpec.ConfigValue<List<? extends String>> MID_GAME_ITEMS = BUILDER.comment("Items that can be discovered from a Cracking Geode")
            .defineListAllowEmpty("MidGameItems",
                    List.of("minecraft:iron_sword",
                            "minecraft:iron_pickaxe", "minecraft:iron_axe",
                            "minecraft:iron_shovel", "minecraft:iron_hoe",
                            "minecraft:golden_sword",
                            "minecraft:golden_pickaxe","minecraft:golden_axe",
                            "minecraft:golden_shovel","minecraft:golden_hoe",
                            "minecraft:iron_helmet","minecraft:iron_chestplate",
                            "minecraft:iron_leggings","minecraft:iron_boots",
                            "minecraft:chain_helmet","minecraft:chain_chestplate",
                            "minecraft:chain_leggings","minecraft:chain_boots",
                            "minecraft:golden_helmet","minecraft:golden_chestplate",
                            "minecraft:golden_leggings","minecraft:golden_boots"
                    ), Config::validateItemName);
    private static final ModConfigSpec.ConfigValue<List<? extends String>> LATE_GAME_ITEMS = BUILDER.comment("Items that can be discovered from a Cracking Geode")
            .defineListAllowEmpty("LateGameItems",
                    List.of("minecraft:diamond_sword",
                            "minecraft:diamond_pickaxe", "minecraft:diamond_axe",
                            "minecraft:diamond_shovel", "minecraft:diamond_hoe",
                            "minecraft:netherite_sword",
                            "minecraft:netherite_pickaxe","minecraft:netherite_axe",
                            "minecraft:netherite_shovel","minecraft:netherite_hoe",
                            "minecraft:diamond_helmet","minecraft:diamond_chestplate",
                            "minecraft:diamond_leggings","minecraft:diamond_boots",
                            "minecraft:netherite_helmet","minecraft:netherite_chestplate",
                            "minecraft:netherite_leggings","minecraft:netherite_boots"
                    ), Config::validateItemName);


    private static final ModConfigSpec.ConfigValue<List<? extends String>> DIRT_COVERED_QUALITIES = BUILDER.comment("Qualities that can be set on discovered Items. Use FILE NAME")
            .defineListAllowEmpty("DirtQualities",
                    List.of("seedling","growing","rooted","living"), Config::validateItemName);
    private static final ModConfigSpec.ConfigValue<List<? extends String>> CRACKED_GEODE_QUALITIES = BUILDER.comment("Qualities that can be set on discovered Items. Use FILE NAME")
            .defineListAllowEmpty("GeodeQualities",
                    List.of("rough","cut","geometric","brilliant"), Config::validateItemName);
    private static final ModConfigSpec.ConfigValue<List<? extends String>> FROZEN_QUALITIES = BUILDER.comment("Qualities that can be set on discovered Items. Use FILE NAME")
            .defineListAllowEmpty("FrozenQualities",
                    List.of("frostbitten","icy","cryogenic","glacial"), Config::validateItemName);
    private static final ModConfigSpec.ConfigValue<List<? extends String>> FOSSILIZED_QUALITIES = BUILDER.comment("Qualities that can be set on discovered Items. Use FILE NAME")
            .defineListAllowEmpty("FossilizedQualities",
                    List.of("rusty","ancient","hallowed","prehistoric"), Config::validateItemName);
    private static final ModConfigSpec.ConfigValue<List<? extends String>> OCEAN_QUALITIES = BUILDER.comment("Qualities that can be set on discovered Items. Use FILE NAME")
            .defineListAllowEmpty("OceanQualities",
                    List.of("soaking","oceanic","aquatic","atlantic"), Config::validateItemName);

    private static final ModConfigSpec.ConfigValue<Integer> MAX_AMETHYST_IMBUE =
            BUILDER.comment("Sets the maximum amount of times you can imbue a Refinement Item with Amethyst in a Tinkers Table")
                    .define("AmethystImbueMax", 3);




    static final ModConfigSpec SPEC = BUILDER.build();


    //Refinement Stats
    public static int AmethystImbueMax = 3;


    //Quality Benefits
    public static int QualityDurability = 2;
    public static Boolean UnbreakableRadiant = true;

    //Qualities
    public static List<ItemStack> EarlyGameItems = new ArrayList<>();
    public static List<ItemStack> MidGameItems = new ArrayList<>();
    public static List<ItemStack> LateGameItems = new ArrayList<>();

    public static List<String> DirtQualities = new ArrayList<>();
    public static List<String> GeodeQualities = new ArrayList<>();
    public static List<String> FrozenQualities = new ArrayList<>();
    public static List<String> FossilizedQualities = new ArrayList<>();
    public static List<String> OceanQualities = new ArrayList<>();


    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(ResourceLocation.parse(itemName));
    }

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {

        QualityDurability = QUALITY_DURABILITY_SCALE.get();
        UnbreakableRadiant = UNBREAKABLE_RADIANT.get();
        AmethystImbueMax = MAX_AMETHYST_IMBUE.get();


        for (String entry : EARLY_GAME_ITEMS.get())
        {
            if(convertStringToItem(entry) != null)
            {
                EarlyGameItems.add(convertStringToItem(entry));
            }
        }
        for (String entry : MID_GAME_ITEMS.get())
        {
            if(convertStringToItem(entry) != null)
            {
                MidGameItems.add(convertStringToItem(entry));
            }
        }
        for (String entry : LATE_GAME_ITEMS.get())
        {
            if(convertStringToItem(entry) != null)
            {
                LateGameItems.add(convertStringToItem(entry));
            }
        }


        DirtQualities.addAll(DIRT_COVERED_QUALITIES.get());
        GeodeQualities.addAll(CRACKED_GEODE_QUALITIES.get());
        FrozenQualities.addAll(FROZEN_QUALITIES.get());
        FossilizedQualities.addAll(FOSSILIZED_QUALITIES.get());
        OceanQualities.addAll(OCEAN_QUALITIES.get());
    }

    public static ItemStack convertStringToItem(String item){
        ResourceLocation id = ResourceLocation.tryParse(item);
        if(id == null){return ItemStack.EMPTY;}
        Item convert = BuiltInRegistries.ITEM.get(id);
        if(convert == Items.AIR){return ItemStack.EMPTY;}
        return  new ItemStack(convert);
    }
}
