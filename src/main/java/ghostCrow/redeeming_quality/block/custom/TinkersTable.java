package ghostCrow.redeeming_quality.block.custom;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import ghostCrow.redeeming_quality.block.RQBlockEntity;
import ghostCrow.redeeming_quality.block.entity.TinkersTableEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

import java.awt.*;

public class TinkersTable extends BaseEntityBlock {
    public  static final MapCodec<TinkersTable> CODEC = simpleCodec(TinkersTable::new);
    private static final Logger LOGGER = LogUtils.getLogger();
    public static final IntegerProperty AMETHYST_COUNT = IntegerProperty.create("amethyst",0,4);


    public TinkersTable(Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(AMETHYST_COUNT,0));
    }


    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                              Player player, InteractionHand hand, BlockHitResult hitResult)
    {
        int amethystStored = state.getValue(AMETHYST_COUNT);
        if(stack.getItem() == Items.AMETHYST_SHARD)
        {
            if (!level.isClientSide() && state.getValue(AMETHYST_COUNT) != 4)
            {
                amethystStored++;
                player.getItemInHand(hand).consume(1, player);
                setAmethystCount(level,pos,state,amethystStored);
            }
        }
        else {
            if(level.getBlockEntity(pos) instanceof TinkersTableEntity table)
            {
                if(!level.isClientSide())
                {
                    player.openMenu(new SimpleMenuProvider(table, Component.literal("Refining")), pos);
                }
            }
        }
        if (stack.isEmpty())
        {
            if (!level.isClientSide() && state.getValue(AMETHYST_COUNT) != 0 && player.isCrouching())
            {
                amethystStored--;
                player.addItem(new ItemStack(Items.AMETHYST_SHARD, 1));
                setAmethystCount(level,pos,state,amethystStored);
            }

            if(level.getBlockEntity(pos) instanceof TinkersTableEntity table)
            {
                if(!level.isClientSide())
                {
                    player.openMenu(new SimpleMenuProvider(table, Component.literal("Tinkering")), pos);
                }
            }



        }
        return ItemInteractionResult.SUCCESS;
    }

    //Blockstates
    public static void setAmethystCount(Level level, BlockPos pos, BlockState state, int amount)
    {
        level.setBlock(pos, state.setValue(AMETHYST_COUNT, amount), Block.UPDATE_ALL);
    }
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AMETHYST_COUNT);
    }


    // Block Entity Register and Setup
    @Override
    protected MapCodec<? extends  BaseEntityBlock> codec(){
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new TinkersTableEntity(blockPos, blockState);
    }
    @Override
    protected RenderShape getRenderShape(BlockState blockState) {
        return RenderShape.MODEL;
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType)
    {
        if(level.isClientSide())
        {return null;}

        return createTickerHelper(blockEntityType, RQBlockEntity.TINKERS_TABLE_BE.get(),
                (level1, blockPos, blockstate, blockEntity) ->
                        blockEntity.tick(level1, blockPos, blockstate));
    }
    @Override
    protected void onRemove(BlockState blockState, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if(blockState.getBlock() != newState.getBlock())
        {
            if (level.getBlockEntity(pos) instanceof  TinkersTableEntity tinkersTable){
                tinkersTable.drops();
                level.updateNeighbourForOutputSignal(pos, this);
            }
        }

        super.onRemove(blockState, level, pos, newState, movedByPiston);
    }



}
