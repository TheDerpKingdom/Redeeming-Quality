package ghostCrow.redeeming_quality.loot;

import com.mojang.serialization.MapCodec;
import ghostCrow.redeeming_quality.Redeeming_quality;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class RQLootModifier {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIERS = DeferredRegister.create(
            NeoForgeRegistries.GLOBAL_LOOT_MODIFIER_SERIALIZERS, Redeeming_quality.MODID
    );

    public static final Supplier<MapCodec<? extends IGlobalLootModifier>> ADD_ITEM =
            LOOT_MODIFIERS.register("add_item", () -> AddItemModifier.CODEC);




    public static void register(IEventBus eventBus)
    {
        LOOT_MODIFIERS.register(eventBus);
    }

}
