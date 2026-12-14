package ghostCrow.redeeming_quality.component;

import com.mojang.serialization.Codec;
import ghostCrow.redeeming_quality.Redeeming_quality;
import ghostCrow.redeeming_quality.quality.ability.QualityAbility;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.UnaryOperator;

public class ModifierComponents {
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENT_TYPES =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Redeeming_quality.MODID);

    private static <T> DeferredHolder<DataComponentType<?>, DataComponentType<T>> register(String name,
                                                                                           UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        return DATA_COMPONENT_TYPES.register(name, () -> builderOperator.apply(DataComponentType.builder()).build());
    }
    public static void register(IEventBus eventBus) {
        DATA_COMPONENT_TYPES.register(eventBus);
    }

    //Creation


    //Register
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<QualityAbility>> ITEM_ABILITY = DATA_COMPONENT_TYPES.register("item_ability",
            () -> DataComponentType.<QualityAbility>builder()
                    .persistent(QualityAbility.CODEC)
                    .networkSynchronized(QualityAbility.STREAM_CODEC)
                    .build());
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<List<ItemStack>>> REFINEMENTS = DATA_COMPONENT_TYPES.register("refinements",
            () -> DataComponentType.<List<ItemStack>>builder()
                    .persistent(ItemStack.CODEC.listOf())
                    .networkSynchronized(ItemStack.LIST_STREAM_CODEC)
                    .build());
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> AMETHYST_IMBUED = DATA_COMPONENT_TYPES.register("amethyst_imbued",
            () -> DataComponentType.<Integer>builder()
                    .persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.INT)
                    .build());

}
