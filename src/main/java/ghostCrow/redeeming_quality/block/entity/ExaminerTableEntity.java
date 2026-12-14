package ghostCrow.redeeming_quality.block.entity;

import com.mojang.logging.LogUtils;
import ghostCrow.redeeming_quality.block.RQBlockEntity;
import ghostCrow.redeeming_quality.component.ForgottenItemComponents;
import ghostCrow.redeeming_quality.item.forgotten_items.ForgottenItem;
import ghostCrow.redeeming_quality.quality.Quality;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.joml.Vector3f;
import org.slf4j.Logger;

import javax.annotation.Nullable;
import java.util.Objects;
import java.util.Random;

public class ExaminerTableEntity  extends BlockEntity {
    public static int currentTick;
    public static int maxTick = 60;
    public static int points;
    public static int chosenTick;
    public int clickedTick;
    private static final Logger LOGGER = LogUtils.getLogger();
    public int cycleCount = 0;
    public int maxCycleCount = 3;
    public int currentCycle = 0;
    public DustParticleOptions indicator;
    public Boolean clicked = false;

    public final ItemStackHandler inventory = new ItemStackHandler(1){
        @Override
        protected int getStackLimit(int slot, ItemStack stack) {
            return 1;
        }

        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
            if(!level.isClientSide()) {
                level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
            }
        }
    };
    public ExaminerTableEntity(BlockPos pos, BlockState blockState) {
        super(RQBlockEntity.EXAMINERS_TABLE_BE.get(), pos, blockState);
    }
    public void drops() {
        SimpleContainer inv = new SimpleContainer(inventory.getSlots());
        for(int i = 0; i < inventory.getSlots(); i++) {
            inv.setItem(i, inventory.getStackInSlot(i));
        }

        Containers.dropContents(this.level, this.worldPosition, inv);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries)
    {
        super.saveAdditional(tag, registries);
        tag.put("inventory", inventory.serializeNBT(registries));
    }
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries)
    {
        super.loadAdditional(tag, registries);
        inventory.deserializeNBT(registries, tag.getCompound("inventory"));
    }


    public void clientTick(Level level, BlockPos blockPos, BlockState blockstate)
    {
        Item input = inventory.getStackInSlot(0).getItem();
        if(chosenTick >= 0 && input instanceof ForgottenItem)
        {
            particleIndicator(level,blockPos,getDistanceColor(currentTick));
        }
    }

    //Examining Items Given
    public void tick(Level level, BlockPos blockPos, BlockState blockstate) {
        Item input = inventory.getStackInSlot(0).getItem();
        RandomSource random = level.getRandom();

        if(input instanceof ForgottenItem forgottenItem)
        {
            if(chosenTick == -1)
            {chosenTick = random.nextIntBetweenInclusive(0,maxTick);}
           if(chosenTick >= 0)
           {

               if (clickedTick != -1 && currentCycle <= cycleCount) {
                   points += convertRankToPoints(getClickRank());
                   currentCycle += 1;
                   clickedTick = -1;
               }


               if(currentTick <= maxTick && cycleCount < maxCycleCount)
               {
                   currentTick++;
               }
               else if (currentTick >= maxTick) {
                   currentTick = 0;
                   cycleCount += 1;
                   clicked = false;
                   if(points == 0)
                   {
                       failedExamination(level, blockPos);
                   }
                   if(cycleCount == maxCycleCount)
                   {
                       SucceededExamination(level, blockPos, points, random);
                   }
               }
           }
        }

    }

    //Actual Processes
    public void ToolUsed(Boolean CorrectTool)
    {
        if(!clicked && CorrectTool) {
            clickedTick = currentTick;
            clicked = true;
        }
    }

    public void failedExamination(Level level, BlockPos pos)
    {
        inventory.setStackInSlot(0,ItemStack.EMPTY);
        level.playSound(null, pos, SoundEvents.ITEM_BREAK, SoundSource.BLOCKS);
        ResetTable();
    }
    public void SucceededExamination(Level level, BlockPos pos, int finalPoints, RandomSource random)
    {
        inventory.setStackInSlot(0, discoveredArtifact(random, level, finalPoints));
        level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.BLOCKS);
        ResetTable();
    }

    public String getClickRank()
    {
        if((chosenTick - 5) < clickedTick && clickedTick > (chosenTick + 5))
        {return "Radiant";}
        else if((chosenTick - 10) > clickedTick && clickedTick < (chosenTick + 10))
        {return "Perfect";}
        else if((chosenTick - 20) > clickedTick && clickedTick <  (chosenTick + 20))
        {return "Good";}
        else if((chosenTick - 30) > clickedTick && clickedTick <  (chosenTick + 30))
        {return "Bad";}
        else {return "Fail";}
    }

    public DustParticleOptions getDistanceColor(int tick)
    {
        if((chosenTick - 5) <= tick && tick >= (chosenTick + 5))
            {return new DustParticleOptions((new Vector3f(255,0,255)), 1);}
        if((chosenTick - 10) >= tick && tick <= (chosenTick + 10))
            {return new DustParticleOptions((new Vector3f(0,255,0)), 1);}
        if((chosenTick - 20) >= tick && tick <=  (chosenTick + 20))
            {return new DustParticleOptions((new Vector3f(255,255,0)), 1);}
        if((chosenTick - 30) >= tick && tick <=  (chosenTick + 30))
            {return new DustParticleOptions((new Vector3f(255,0,0)), 1);}
        if((chosenTick - 40) >= tick && tick <=  (chosenTick + 40))
            {return new DustParticleOptions((new Vector3f(255,0,0)), 1);}
        else
            {return new DustParticleOptions((new Vector3f(255,0,0)), 1);}
    }

    public void particleIndicator(Level level, BlockPos pos, DustParticleOptions dust)
    {
        double x = pos.getX() + 1;
        double y = pos.getY() + 1.25;
        double z = pos.getZ();

        double x1 = pos.getX();
        double y1 = pos.getY() + 1.25;
        double z1 = pos.getZ() + 1;

        double x2 = pos.getX();
        double y2 = pos.getY() + 1.25;
        double z2 = pos.getZ();

        double x3 = pos.getX() + 1;
        double y3 = pos.getY() + 1.25;
        double z3 = pos.getZ() + 1;


        level.addParticle(dust,x,y,z, 0,0, 0);
        level.addParticle(dust,x1,y1,z1, 0,0, 0);
        level.addParticle(dust,x2,y2,z2, 0,0, 0);
        level.addParticle(dust,x3,y3,z3, 0,0, 0);
    }

    public int convertRankToPoints(String rank)
    {
        if(Objects.equals(rank, "Radiant"))
        {return 4;}
        else if(Objects.equals(rank, "Perfect"))
        {return 3;}
        else if(Objects.equals(rank, "Good"))
        {return 2;}
        else if(Objects.equals(rank, "Bad"))
        {return 1;}
        else {return 0;}
    }

    public ItemStack discoveredArtifact(RandomSource random, Level level, int pointsWon)
    {
        ItemStack initalItem = inventory.getStackInSlot(0);
        if(inventory.getStackInSlot(0).getItem() instanceof ForgottenItem)
        {
            Item DiscoveredItem = ForgottenItem.discoverItem(initalItem.
                    get(ForgottenItemComponents.POTENTIAL_ITEMS),random);
            Quality DiscoveredQuality = ForgottenItem.discoverQuality(initalItem.get(ForgottenItemComponents.POTENTIAL_QUALITY),
                    pointsWon,level,random);

            if (DiscoveredItem != null && DiscoveredQuality != null)
            {
                return ForgottenItem.addQualityToItem(DiscoveredItem,DiscoveredQuality,level);
            }

        }
        return  null;
    }

    public void ResetTable()
    {
        currentTick = 0;
        chosenTick = -1;
        currentCycle = 0;
        cycleCount = 0;
        points = 0;

    }


    //Save and Load Data
    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider pRegistries) {
        return saveWithoutMetadata(pRegistries);
    }


}
