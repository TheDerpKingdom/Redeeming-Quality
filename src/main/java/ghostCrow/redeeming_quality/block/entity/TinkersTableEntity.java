package ghostCrow.redeeming_quality.block.entity;

import com.mojang.logging.LogUtils;
import ghostCrow.redeeming_quality.Config;
import ghostCrow.redeeming_quality.block.RQBlockEntity;
import ghostCrow.redeeming_quality.block.custom.TinkersTable;
import ghostCrow.redeeming_quality.component.ForgottenItemComponents;
import ghostCrow.redeeming_quality.component.ModifierComponents;
import ghostCrow.redeeming_quality.datagen.GenerateModifiers;
import ghostCrow.redeeming_quality.item.forgotten_items.ForgottenItem;
import ghostCrow.redeeming_quality.quality.Quality;
import ghostCrow.redeeming_quality.quality.refinement.Refinement;
import ghostCrow.redeeming_quality.quality.refinement.RefinementItems;
import ghostCrow.redeeming_quality.screen.custom.TinkersTableMenu;
import ghostCrow.redeeming_quality.util.ModTag;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TinkersTableEntity extends BlockEntity implements MenuProvider {
    public Boolean ItemsImbued = false;
    private static final Logger LOGGER = LogUtils.getLogger();
    private ItemStack lastRefiner1 = ItemStack.EMPTY;
    private ItemStack lastRefiner2 = ItemStack.EMPTY;
    private ItemStack lastRefiner3 = ItemStack.EMPTY;
    private ItemStack lastRefiner4 = ItemStack.EMPTY;
    private ItemStack lastCraft = ItemStack.EMPTY;
    private boolean craftReset = false;


    //Inventory Menu and Manager
    public final ItemStackHandler inventory = new ItemStackHandler(6) {
        @Override
        protected int getStackLimit(int slot, ItemStack stack) {
            return 1;
        }

        @Override
        protected void onContentsChanged(int slot) {

            ItemStack refiner1 = getStackInSlot(1);
            ItemStack refiner2 = getStackInSlot(2);
            ItemStack refiner3 = getStackInSlot(3);
            ItemStack refiner4 = getStackInSlot(4);


            ItemStack currentCraft = getStackInSlot(5);
            if (slot == 5 && !lastCraft.isEmpty() && currentCraft.isEmpty()
                    && !craftReset && getStackInSlot(0) != ItemStack.EMPTY) {
                ClearTable();
            }

            if (slotChanged(slot, 1, lastRefiner1, refiner1) && !lastCraft.isEmpty()) {
                ResetItem();
            }
            if (slotChanged(slot, 2, lastRefiner2, refiner2) && !lastCraft.isEmpty()) {
                ResetItem();
            }
            if (slotChanged(slot, 3, lastRefiner3, refiner3) && !lastCraft.isEmpty()) {
                ResetItem();
            }
            if (slotChanged(slot, 4, lastRefiner4, refiner4) && !lastCraft.isEmpty()) {
                ResetItem();
            }

            if (!level.isClientSide()) {
                level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);

            }
            lastRefiner1 = refiner1.copy();
            lastRefiner2 = refiner2.copy();
            lastRefiner3 = refiner3.copy();
            lastRefiner4 = refiner4.copy();
            lastCraft = currentCraft.copy();

            setChanged();
        }
    };


    public boolean slotChanged(int slot, int target, ItemStack previous, ItemStack current) {
        if (slot == target && !previous.isEmpty() &&
                (current.isEmpty()
                        || !ItemStack.isSameItemSameComponents(previous, current)
                        || current.getCount() < previous.getCount())) {
            return true;
        }
        return false;
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("Tinkering");
    }

    @Override
    public @org.jetbrains.annotations.Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new TinkersTableMenu(containerId, playerInventory, this);
    }


    public void drops() {
        SimpleContainer inv = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i < inventory.getSlots(); i++) {
            inv.setItem(i, inventory.getStackInSlot(i));
        }

        Containers.dropContents(this.level, this.worldPosition, inv);
    }


    //Block Entity and Ticks
    public TinkersTableEntity(BlockPos pos, BlockState blockState) {
        super(RQBlockEntity.TINKERS_TABLE_BE.get(), pos, blockState);
    }

    public void tick(Level level, BlockPos blockPos, BlockState blockstate) {
        int currentAmethyst = blockstate.getValue(TinkersTable.AMETHYST_COUNT);
        // Slot Zero (0) is our input slot in which the item to be modified goes
        // Slot One to Four (1),(2),(3),(4) are modifying slots which influences the final result
        // Slot Five (5) is our output slot
        ItemStack duplicatedItem = ItemStack.EMPTY;
        if (inventory.getStackInSlot(0) != ItemStack.EMPTY) {
            duplicatedItem = inventory.getStackInSlot(0).copy();
            if (duplicatedItem.has(ModifierComponents.REFINEMENTS)) {
                GetCurrentItemRefinements(duplicatedItem);
                inventory.setStackInSlot(0, OriginalItem(inventory.getStackInSlot(0), level));
            }
        }


        if (!ItemsImbued && currentAmethyst >= 1) {
            ImbueAllSlots(blockstate, blockPos, level, currentAmethyst);
        }
        if (duplicatedItem != ItemStack.EMPTY) {
            if (duplicatedItem.is(ModTag.Items.REFINABLE) && RefinmentItemSlotted(level)) {
                ItemStack finalItem = ItemStack.EMPTY;
                for (int i = 1; i < 5; i++) {
                    finalItem = ImbueItem(duplicatedItem, i);
                }

                if (finalItem != ItemStack.EMPTY) {
                    inventory.setStackInSlot(5, FinalRefinement(finalItem, level));
                }

            } else if (!RefinmentItemSlotted(level)) {
                inventory.setStackInSlot(5, ItemStack.EMPTY);
            }
        } else {
            inventory.setStackInSlot(5, ItemStack.EMPTY);
        }
    }


    //Crafting Processes
    public void GetCurrentItemRefinements(ItemStack item) {
        int refinements = item.get(ModifierComponents.REFINEMENTS).size();
        for (int i = 0; i < refinements; i++) {
            inventory.setStackInSlot(i + 1, item.get(ModifierComponents.REFINEMENTS).get(i));
        }

    }

    public void ClearTable() {
        for (int i = 0; i < 5; i++) {
            inventory.setStackInSlot(i, ItemStack.EMPTY);
        }
    }

    public void ResetItem() {
        craftReset = true;
        if (inventory.getStackInSlot(5) != ItemStack.EMPTY) {
            inventory.setStackInSlot(5, inventory.getStackInSlot(0).copy());
        }
    }

    public ItemStack OriginalItem(ItemStack current, Level level)
    {
        String sourceItem = current.getItem().toString();
        String item = StringUtils.substringAfter(sourceItem, ":");
        ResourceLocation id = ResourceLocation.tryParse(item);

        if(id == null)
        {return ItemStack.EMPTY;}
        Item convert = BuiltInRegistries.ITEM.get(id);
        if(convert == Items.AIR)
        {return ItemStack.EMPTY;}
        ItemStack original = new ItemStack(convert);


        if(current.has(ForgottenItemComponents.QUALITY))
        {
            Quality originalQuality = current.get(ForgottenItemComponents.QUALITY);
            original = ForgottenItem.addQualityToItem(convert, originalQuality, level);
        }

        return original;
    }

    public void ImbueAllSlots(BlockState state, BlockPos pos, Level level, int currentAmethyst)
    {
        for (int i = 1; i < currentAmethyst + 1; i++) {
            if(inventory.getStackInSlot(i) != ItemStack.EMPTY )
            {
                if(!inventory.getStackInSlot(i).has(ModifierComponents.AMETHYST_IMBUED))
                {
                    ItemStack ImbuedItem = UpgradeRefinementItem(inventory.getStackInSlot(i));
                    inventory.setStackInSlot(i,ImbuedItem);
                    TinkersTable.setAmethystCount(level, pos, state, currentAmethyst - 1);
                }
                else if (inventory.getStackInSlot(i).get(ModifierComponents.AMETHYST_IMBUED) < Config.AmethystImbueMax) {
                    ItemStack ImbuedItem = UpgradeRefinementItem(inventory.getStackInSlot(i));
                    inventory.setStackInSlot(i,ImbuedItem);
                    TinkersTable.setAmethystCount(level, pos, state, currentAmethyst - 1);
                }
                else {continue;}
            }
            else if(inventory.getStackInSlot(i) == ItemStack.EMPTY)
            {
                continue;
            }
            return;
        }
    }

    public ItemStack UpgradeRefinementItem(ItemStack Base)
    {
        if(Base.has(ModifierComponents.AMETHYST_IMBUED))
        {
            int currentLevel = Base.get(ModifierComponents.AMETHYST_IMBUED);
            if(currentLevel < Config.AmethystImbueMax)
            {
                Base.set(ModifierComponents.AMETHYST_IMBUED,currentLevel + 1);
            }
        }
        else
        {
            Base.set(ModifierComponents.AMETHYST_IMBUED,1);

        }
        return  Base;
    }

    public Boolean RefinmentItemSlotted(Level level) {
        if (RefinementItems.getRefinementSource(inventory.getStackInSlot(1), level) != null
                || RefinementItems.getRefinementSource(inventory.getStackInSlot(2), level) != null
                || RefinementItems.getRefinementSource(inventory.getStackInSlot(3), level) != null
                || RefinementItems.getRefinementSource(inventory.getStackInSlot(4), level) != null)
        {
            return true;
        }
        else {return  false;}
    }

    public ItemStack FinalRefinement(ItemStack item,Level level)
    {
        craftReset = false;
        for (int i = 0; i < item.get(ModifierComponents.REFINEMENTS).size(); i++) {
            ItemStack currentItemRefiner = item.get(ModifierComponents.REFINEMENTS).get(i);
            float finalImbueLevel = 1;
            Refinement currentRefinement = RefinementItems.getRefinementSource(currentItemRefiner, level);
            float imbuementLevel;

            int currentRefinementAttributes =  currentRefinement.Attributes().size();
            if(currentRefinementAttributes == 1)
            {
                if(currentItemRefiner.has(ModifierComponents.AMETHYST_IMBUED))
                {
                    imbuementLevel = currentItemRefiner.get(ModifierComponents.AMETHYST_IMBUED);
                    float multipliedLevel = imbuementLevel * 1.5f;
                    finalImbueLevel = multipliedLevel + currentRefinement.Values().get(0);
                }
                ItemAttributeModifiers currentStats = item.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
                if(Objects.equals(currentRefinement.Type(), "Multiplied")) {
                    item.set(DataComponents.ATTRIBUTE_MODIFIERS, sortedMultipliedAttribute(item,currentRefinement, currentStats, 0, i, finalImbueLevel));
                }
                else {
                    item.set(DataComponents.ATTRIBUTE_MODIFIERS, sortedAdditionalAttribute(item,currentRefinement, currentStats, 0, i, finalImbueLevel));

                }
            }
            else
            {
                for (int j = 0; j < currentRefinementAttributes; j++) {
                    if(currentItemRefiner.has(ModifierComponents.AMETHYST_IMBUED))
                    {
                        imbuementLevel = currentItemRefiner.get(ModifierComponents.AMETHYST_IMBUED);
                        float multipliedLevel = imbuementLevel * 1.5f;
                        finalImbueLevel = multipliedLevel + currentRefinement.Values().get(j);
                    }

                    ItemAttributeModifiers currentStats = item.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
                    if(Objects.equals(currentRefinement.Type(), "Multiplied")) {
                        item.set(DataComponents.ATTRIBUTE_MODIFIERS, sortedMultipliedAttribute(item, currentRefinement, currentStats, j, i, finalImbueLevel));
                    }
                    else {
                        item.set(DataComponents.ATTRIBUTE_MODIFIERS, sortedAdditionalAttribute(item, currentRefinement, currentStats, j, i, finalImbueLevel));

                    }
                }
            }
        }



        return item;
    }

    public ItemStack ImbueItem(ItemStack base, int current)
    {
        ItemStack slot = inventory.getStackInSlot(current);
        if(base.has(ModifierComponents.REFINEMENTS))
        {
            if(slot != ItemStack.EMPTY && getRefinmentInSlot(current) != null)
            {
                base.update(ModifierComponents.REFINEMENTS,
                        List.of(),
                        itemChange -> {
                        List<ItemStack> newItem = new ArrayList<>(itemChange);
                        newItem.add(slot);
                        return  List.copyOf(newItem);
                    }
                );
            } else if (slot == ItemStack.EMPTY || getRefinmentInSlot(current) == null) {
                base.update(ModifierComponents.REFINEMENTS,
                        List.of(),
                        itemChange -> {
                            List<ItemStack> newItem = new ArrayList<>(itemChange);
                            newItem.remove(slot);
                            return  List.copyOf(newItem);
                        }
                );
            }
        }
        else
        {
            if(slot != ItemStack.EMPTY && getRefinmentInSlot(current) != null)
            {
                base.set(ModifierComponents.REFINEMENTS, List.of(slot));
            }
        }

        return  base;
    }


    public Refinement getRefinmentInSlot(int slot)
    {
        if (inventory.getStackInSlot(slot) != ItemStack.EMPTY)
        {
            if (RefinementItems.getRefinementSource(inventory.getStackInSlot(slot), level) != null)
            {return RefinementItems.getRefinementSource(inventory.getStackInSlot(slot), level);}
            else {return  null;}
        }
        else {return  null;}

    }


    public static ItemAttributeModifiers sortedMultipliedAttribute(ItemStack item, Refinement refinement,
                                                         ItemAttributeModifiers current,
                                                         int count, int currentRefinement,
                                                         float imbuementMultiplier)
    {
        if (item.is(ModTag.Items.WEAPONS))
        {
            ItemAttributeModifiers addToCurrent = current.withModifierAdded(
                    refinement.Attributes().get(count),
                    new AttributeModifier(
                            GenerateModifiers.createNewModifier("refinement_modifier_tool", currentRefinement),
                            refinement.Values().get(count) * imbuementMultiplier,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    ),
                    EquipmentSlotGroup.MAINHAND
            );
            return addToCurrent;
        }
        else if (item.is(ModTag.Items.TOOLS))
        {
            ItemAttributeModifiers addToCurrent = current.withModifierAdded(
                    refinement.Attributes().get(count),
                    new AttributeModifier(
                            GenerateModifiers.createNewModifier("refinement_modifier_tool", currentRefinement),
                            refinement.Values().get(count) * imbuementMultiplier,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    ),
                    EquipmentSlotGroup.MAINHAND
            );
            return addToCurrent;
        }
        else if (item.is(ModTag.Items.ARMOR) && item.getItem() instanceof ArmorItem armor)
        {
            if (item.is(ItemTags.HEAD_ARMOR) )
            {
                ItemAttributeModifiers defense = current.withModifierAdded(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_defense_helmet", 0),
                                armor.getDefense(),
                                AttributeModifier.Operation.ADD_VALUE
                                ),
                        EquipmentSlotGroup.HEAD
                );
                ItemAttributeModifiers completed = defense.withModifierAdded(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_toughness_helmet", 0),
                                armor.getToughness(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                );
                ItemAttributeModifiers addToCurrent = completed.withModifierAdded(
                        refinement.Attributes().get(count),
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_modifier_helmet", currentRefinement),
                                refinement.Values().get(count) * imbuementMultiplier,
                                AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                        ),
                        EquipmentSlotGroup.HEAD
                );
                return addToCurrent;
            }
            else if (item.is(ItemTags.CHEST_ARMOR))
            {
                ItemAttributeModifiers defense = current.withModifierAdded(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_defense_chestplate", 0),
                                armor.getDefense(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                );
                ItemAttributeModifiers completed = defense.withModifierAdded(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_toughness_chestplate", 0),
                                armor.getToughness(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                );

                ItemAttributeModifiers addToCurrent = completed.withModifierAdded(
                        refinement.Attributes().get(count),
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_modifier_chestplate", currentRefinement),
                                refinement.Values().get(count) * imbuementMultiplier,
                                AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                        ),
                        EquipmentSlotGroup.CHEST
                );
                return addToCurrent;
            }
            else if (item.is(ItemTags.LEG_ARMOR))
            {
                ItemAttributeModifiers defense = current.withModifierAdded(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_defense_leggings", 0),
                                armor.getDefense(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                );
                ItemAttributeModifiers completed = defense.withModifierAdded(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_toughness_leggings", 0),
                                armor.getToughness(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                );
                ItemAttributeModifiers addToCurrent = completed.withModifierAdded(
                        refinement.Attributes().get(count),
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_modifier_leggings", currentRefinement),
                                refinement.Values().get(count) * imbuementMultiplier,
                                AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                        ),
                        EquipmentSlotGroup.LEGS
                );
                return addToCurrent;
            }
            else
            {
                ItemAttributeModifiers defense = current.withModifierAdded(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_defense_boots", 0),
                                armor.getDefense(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                );
                ItemAttributeModifiers completed = defense.withModifierAdded(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_toughness_boots", 0),
                                armor.getToughness(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                );
                ItemAttributeModifiers addToCurrent = completed.withModifierAdded(
                        refinement.Attributes().get(count),
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_modifier_boots", currentRefinement),
                                refinement.Values().get(count) * imbuementMultiplier,
                                AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                        ),
                        EquipmentSlotGroup.FEET
                );
                return addToCurrent;
            }
        }
        else
        {
            ItemAttributeModifiers addToCurrent = current.withModifierAdded(
                    refinement.Attributes().get(count),
                    new AttributeModifier(
                            GenerateModifiers.createNewModifier("refinement_modifier_tool", currentRefinement),
                            refinement.Values().get(count) * imbuementMultiplier,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    ),
                    EquipmentSlotGroup.MAINHAND
            );
            return addToCurrent;
        }

    }
    public static ItemAttributeModifiers sortedAdditionalAttribute(ItemStack item, Refinement refinement,
                                                                   ItemAttributeModifiers current,
                                                                   int count, int currentRefinement,
                                                                   float imbuementMultiplier)
    {
        if (item.is(ModTag.Items.WEAPONS))
        {
            ItemAttributeModifiers addToCurrent = current.withModifierAdded(
                    refinement.Attributes().get(count),
                    new AttributeModifier(
                            GenerateModifiers.createNewModifier("refinement_modifier_tool", currentRefinement),
                            refinement.Values().get(count) * imbuementMultiplier,
                            AttributeModifier.Operation.ADD_VALUE
                    ),
                    EquipmentSlotGroup.MAINHAND
            );
            return addToCurrent;
        }
        else if (item.is(ModTag.Items.TOOLS))
        {
            ItemAttributeModifiers addToCurrent = current.withModifierAdded(
                    refinement.Attributes().get(count),
                    new AttributeModifier(
                            GenerateModifiers.createNewModifier("refinement_modifier_tool", currentRefinement),
                            refinement.Values().get(count) * imbuementMultiplier,
                            AttributeModifier.Operation.ADD_VALUE
                    ),
                    EquipmentSlotGroup.MAINHAND
            );
            return addToCurrent;
        }
        else if (item.is(ModTag.Items.ARMOR) && item.getItem() instanceof ArmorItem armor)
        {
            if (item.is(ItemTags.HEAD_ARMOR) )
            {
                ItemAttributeModifiers defense = current.withModifierAdded(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_defense_helmet", 0),
                                armor.getDefense(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                );
                ItemAttributeModifiers completed = defense.withModifierAdded(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_toughness_helmet", 0),
                                armor.getToughness(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                );
                ItemAttributeModifiers addToCurrent = completed.withModifierAdded(
                        refinement.Attributes().get(count),
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_modifier_helmet", currentRefinement),
                                refinement.Values().get(count) * imbuementMultiplier,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                );
                return addToCurrent;
            }
            else if (item.is(ItemTags.CHEST_ARMOR))
            {
                ItemAttributeModifiers defense = current.withModifierAdded(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_defense_chestplate", 0),
                                armor.getDefense(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                );
                ItemAttributeModifiers completed = defense.withModifierAdded(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_toughness_chestplate", 0),
                                armor.getToughness(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                );

                ItemAttributeModifiers addToCurrent = completed.withModifierAdded(
                        refinement.Attributes().get(count),
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_modifier_chestplate", currentRefinement),
                                refinement.Values().get(count) * imbuementMultiplier,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                );
                return addToCurrent;
            }
            else if (item.is(ItemTags.LEG_ARMOR))
            {
                ItemAttributeModifiers defense = current.withModifierAdded(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_defense_leggings", 0),
                                armor.getDefense(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                );
                ItemAttributeModifiers completed = defense.withModifierAdded(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_toughness_leggings", 0),
                                armor.getToughness(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                );
                ItemAttributeModifiers addToCurrent = completed.withModifierAdded(
                        refinement.Attributes().get(count),
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_modifier_leggings", currentRefinement),
                                refinement.Values().get(count) * imbuementMultiplier,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                );
                return addToCurrent;
            }
            else
            {
                ItemAttributeModifiers defense = current.withModifierAdded(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_defense_boots", 0),
                                armor.getDefense(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                );
                ItemAttributeModifiers completed = defense.withModifierAdded(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_toughness_boots", 0),
                                armor.getToughness(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                );
                ItemAttributeModifiers addToCurrent = completed.withModifierAdded(
                        refinement.Attributes().get(count),
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("refinement_modifier_boots", currentRefinement),
                                refinement.Values().get(count) * imbuementMultiplier,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                );
                return addToCurrent;
            }
        }
        else
        {
            ItemAttributeModifiers addToCurrent = current.withModifierAdded(
                    refinement.Attributes().get(count),
                    new AttributeModifier(
                            GenerateModifiers.createNewModifier("refinement_modifier_tool", currentRefinement),
                            refinement.Values().get(count) * imbuementMultiplier,
                            AttributeModifier.Operation.ADD_VALUE
                    ),
                    EquipmentSlotGroup.MAINHAND
            );
            return addToCurrent;
        }

    }


    //Save Info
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
