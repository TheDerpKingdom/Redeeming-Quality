package ghostCrow.redeeming_quality.block.custom;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import ghostCrow.redeeming_quality.block.RQBlockEntity;
import ghostCrow.redeeming_quality.block.entity.ExaminerTableEntity;
import ghostCrow.redeeming_quality.component.ForgottenItemComponents;
import ghostCrow.redeeming_quality.item.forgotten_items.ForgottenItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.slf4j.Logger;

import javax.annotation.Nullable;

public class ExaminerTable extends BaseEntityBlock {
    public  static final MapCodec<ExaminerTable> CODEC = simpleCodec(ExaminerTable::new);


    public ExaminerTable(Properties properties){
        super(properties);
    }
    @Override
    protected MapCodec<? extends  BaseEntityBlock> codec(){
        return CODEC;
    }


    // Block Entity
    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                              Player player, InteractionHand hand, BlockHitResult hitResult)
    {
        if(level.getBlockEntity(pos) instanceof ExaminerTableEntity examinersTable) {
            if (!level.isClientSide()) {
                ItemStackHandler tableInventory = examinersTable.inventory;
                ItemStack Slot0 = tableInventory.getStackInSlot(0);
                if(tableInventory.getStackInSlot(0).getCount() < 1)
                {
                    if (stack.has(ForgottenItemComponents.POTENTIAL_ITEMS)) {
                        tableInventory.setStackInSlot(0, stack);
                        player.swing(hand);
                        player.getItemInHand(hand).consume(1, player);
                        if(examinersTable.chosenTick != -1)
                        {examinersTable.ResetTable();}
                    }

                }
                else  if (examinersTable.inventory.getStackInSlot(0).has(ForgottenItemComponents.POTENTIAL_ITEMS)) {
                    ItemStack tool = getToolToUse(tableInventory.getStackInSlot(0).get(ForgottenItemComponents.CLEANING_TOOL));
                    examinersTable.ToolUsed(stack.getItem() == tool.getItem());
                }
                else if (tableInventory.getStackInSlot(0) != ItemStack.EMPTY && !(Slot0.getItem() instanceof ForgottenItem)) {
                    player.addItem(tableInventory.getStackInSlot(0));
                    tableInventory.setStackInSlot(0, ItemStack.EMPTY);
                }


            }

        }
        return ItemInteractionResult.SUCCESS;
    }

    public static ItemStack getToolToUse(String item){
        ResourceLocation id = ResourceLocation.tryParse(item);
        if(id == null){return ItemStack.EMPTY;}
        Item convert = BuiltInRegistries.ITEM.get(id);
        if(convert == Items.AIR){return ItemStack.EMPTY;}
        return new ItemStack(convert);
    }

    @Override
    protected RenderShape getRenderShape(BlockState blockState) {
        return RenderShape.MODEL;
    }


    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockstate){
        return new ExaminerTableEntity(blockPos, blockstate);
    }

    @Override
    protected void onRemove(BlockState blockState, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if(blockState.getBlock() != newState.getBlock())
        {
            if (level.getBlockEntity(pos) instanceof  ExaminerTableEntity examinetable){
                examinetable.drops();
                level.updateNeighbourForOutputSignal(pos, this);
            }
        }

        super.onRemove(blockState, level, pos, newState, movedByPiston);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType)
    {
        if(level.isClientSide())
        {return  createTickerHelper(blockEntityType, RQBlockEntity.EXAMINERS_TABLE_BE.get(),
                (level1, blockPos, blockstate, blockEntity) ->
                        blockEntity.clientTick(level1, blockPos, blockstate));
        }

        return createTickerHelper(blockEntityType, RQBlockEntity.EXAMINERS_TABLE_BE.get(),
                (level1, blockPos, blockstate, blockEntity) ->
                        blockEntity.tick(level1, blockPos, blockstate));
    }
}
