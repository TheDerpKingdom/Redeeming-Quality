package ghostCrow.redeeming_quality.item;

import ghostCrow.redeeming_quality.Config;
import ghostCrow.redeeming_quality.Redeeming_quality;
import ghostCrow.redeeming_quality.component.ForgottenItemComponents;
import ghostCrow.redeeming_quality.item.forgotten_items.ForgottenItem;
import ghostCrow.redeeming_quality.quality.ItemQuality;
import ghostCrow.redeeming_quality.quality.Quality;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;

public class RQItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Redeeming_quality.MODID);
    public static void register(IEventBus eventBus)
    {
        ITEMS.register(eventBus);
    }


    //Simple Items

    //Complex Items

    public static final DeferredItem<Item> DIRT_COVERED_ITEM = ITEMS.register("dirt_covered_item",
            () -> new ForgottenItem(new Item.Properties()
                    .component(ForgottenItemComponents.POTENTIAL_ITEMS.get(), Config.EarlyGameItems)
                    .component(ForgottenItemComponents.CLEANING_TOOL, "minecraft:brush")
                    .component(ForgottenItemComponents.POTENTIAL_QUALITY, Config.DirtQualities)
            )
    );

    public static final DeferredItem<Item> CRACKED_GEODE = ITEMS.register("cracked_geode",
            () -> new ForgottenItem(new Item.Properties()
                    .component(ForgottenItemComponents.POTENTIAL_ITEMS.get(), Config.MidGameItems)
                    .component(ForgottenItemComponents.CLEANING_TOOL, "minecraft:iron_pickaxe")
                    .component(ForgottenItemComponents.POTENTIAL_QUALITY, Config.GeodeQualities)
            )
    );
    public static final DeferredItem<Item> FROZEN_ITEM = ITEMS.register("frozen_item",
            () -> new ForgottenItem(new Item.Properties()
                    .component(ForgottenItemComponents.POTENTIAL_ITEMS.get(), Config.MidGameItems)
                    .component(ForgottenItemComponents.CLEANING_TOOL, "minecraft:flint_and_steel")
                    .component(ForgottenItemComponents.POTENTIAL_QUALITY, Config.FrozenQualities)
            )
    );
    public static final DeferredItem<Item> FOSSILIZED_ITEM = ITEMS.register("fossilized_item",
            () -> new ForgottenItem(new Item.Properties()
                    .component(ForgottenItemComponents.POTENTIAL_ITEMS.get(), Config.MidGameItems)
                    .component(ForgottenItemComponents.CLEANING_TOOL, "minecraft:iron_shovel")
                    .component(ForgottenItemComponents.POTENTIAL_QUALITY, Config.FossilizedQualities)
            )
    );
    public static final DeferredItem<Item> OCEAN_CRATE = ITEMS.register("ocean_crate",
            () -> new ForgottenItem(new Item.Properties()
                    .component(ForgottenItemComponents.POTENTIAL_ITEMS.get(), Config.MidGameItems)
                    .component(ForgottenItemComponents.CLEANING_TOOL, "minecraft:iron_axe")
                    .component(ForgottenItemComponents.POTENTIAL_QUALITY, Config.OceanQualities)
            )
    );
}
