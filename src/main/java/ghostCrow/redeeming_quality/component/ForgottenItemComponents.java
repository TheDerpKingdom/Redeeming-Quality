package ghostCrow.redeeming_quality.component;

import com.mojang.serialization.Codec;
import ghostCrow.redeeming_quality.Redeeming_quality;
import ghostCrow.redeeming_quality.quality.ItemQuality;
import ghostCrow.redeeming_quality.quality.Quality;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.UnaryOperator;

public class ForgottenItemComponents {
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENT_TYPES =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Redeeming_quality.MODID);

    private static <T> DeferredHolder<DataComponentType<?>, DataComponentType<T>> register(String name,
                                                                                           UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        return DATA_COMPONENT_TYPES.register(name, () -> builderOperator.apply(DataComponentType.builder()).build());
    }
    public static void register(IEventBus eventBus) {
        DATA_COMPONENT_TYPES.register(eventBus);
    }

    //Register
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<List<ItemStack>>> POTENTIAL_ITEMS = DATA_COMPONENT_TYPES.register("potential_item",
            () -> DataComponentType.<List<ItemStack>>builder()
                    .persistent(ItemStack.CODEC.listOf())
                    .networkSynchronized(ItemStack.LIST_STREAM_CODEC)
                    .build());
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<String>> CLEANING_TOOL = DATA_COMPONENT_TYPES.register("cleaning_tool",
            () -> DataComponentType.<String>builder()
                    .persistent(Codec.STRING)
                    .networkSynchronized(ByteBufCodecs.STRING_UTF8)
                    .build());
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<List<String>>> POTENTIAL_QUALITY = DATA_COMPONENT_TYPES.register("potential_qualities",
            () -> DataComponentType.<List<String>>builder()
                    .persistent(Codec.STRING.listOf())
                    .networkSynchronized(ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()))
                    .build());
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Quality>> QUALITY = DATA_COMPONENT_TYPES.register("quality",
            () -> DataComponentType.<Quality>builder()
                    .persistent(Quality.CODEC)
                    .networkSynchronized(Quality.STREAM_CODEC)
                    .build());
}
