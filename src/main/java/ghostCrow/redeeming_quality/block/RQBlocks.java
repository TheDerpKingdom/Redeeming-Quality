package ghostCrow.redeeming_quality.block;

import ghostCrow.redeeming_quality.Redeeming_quality;
import ghostCrow.redeeming_quality.block.custom.ExaminerTable;
import ghostCrow.redeeming_quality.block.custom.TinkersTable;
import ghostCrow.redeeming_quality.item.RQItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class RQBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Redeeming_quality.MODID);

    public static final DeferredBlock<Block> EXAMINER_TABLE = registerBlock("examiner_table",
            () -> new ExaminerTable(BlockBehaviour.Properties.of()
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> TINKERS_TABLE = registerBlock("tinkers_table",
            () -> new TinkersTable(BlockBehaviour.Properties.of()
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)));



    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block)
    {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block)
    {
        RQItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }
    public static void register(IEventBus eventBus)
    {
        BLOCKS.register(eventBus);
    }
}
