package ghostCrow.redeeming_quality.block;

import ghostCrow.redeeming_quality.Redeeming_quality;
import ghostCrow.redeeming_quality.block.entity.ExaminerTableEntity;
import ghostCrow.redeeming_quality.block.entity.TinkersTableEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class RQBlockEntity {
    public static DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, Redeeming_quality.MODID);


    public static  final Supplier<BlockEntityType<ExaminerTableEntity>> EXAMINERS_TABLE_BE =
            BLOCK_ENTITIES.register("examiners_table_be", () -> BlockEntityType.Builder.of(
                            ExaminerTableEntity::new, RQBlocks.EXAMINER_TABLE.get())
                    .build(null));
    public static  final Supplier<BlockEntityType<TinkersTableEntity>> TINKERS_TABLE_BE =
            BLOCK_ENTITIES.register("tinkers_table_be", () -> BlockEntityType.Builder.of(
                            TinkersTableEntity::new, RQBlocks.TINKERS_TABLE.get())
                    .build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
