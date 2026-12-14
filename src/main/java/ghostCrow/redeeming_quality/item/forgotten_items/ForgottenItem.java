package ghostCrow.redeeming_quality.item.forgotten_items;


import ghostCrow.redeeming_quality.Config;
import ghostCrow.redeeming_quality.component.ForgottenItemComponents;
import ghostCrow.redeeming_quality.component.ModifierComponents;
import ghostCrow.redeeming_quality.datagen.GenerateModifiers;
import ghostCrow.redeeming_quality.quality.ItemQuality;
import ghostCrow.redeeming_quality.quality.Quality;
import ghostCrow.redeeming_quality.util.ModTag;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;

import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Unbreakable;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ForgottenItem extends Item {
    public ForgottenItem(Properties properties) {
        super(properties);
    }

    public static Item discoverItem(List<ItemStack> items, RandomSource random){
        if(items == null || items.isEmpty()){return null;}
        int index = random.nextInt(items.size());
        return items.get(index).getItem();
    }
    public static Quality discoverQuality(List<String> quality, int points, Level level, RandomSource random){
        if(quality == null || quality.isEmpty()){return null;}
        Quality chosenQuality = null;
        List<Quality> bad = new ArrayList<>();
        List<Quality> good = new ArrayList<>();
        List<Quality> perfect = new ArrayList<>();
        List<Quality> radiant = new ArrayList<>();

        for(int i = 0; i < quality.size(); i++)// Filter all Qualities listed into their ranks
        {
            int min =  ItemQuality.getQuality(quality.get(i), level).minPoints();
           int max =  ItemQuality.getQuality(quality.get(i), level).maxPoints();
           if (0 <= min && max <= 3){
               bad.add(ItemQuality.getQuality(quality.get(i), level));
           }
           else if (4 <= min && max <= 8) {
               good.add(ItemQuality.getQuality(quality.get(i), level));
           }
           else if (9 <= min && max <= 12) {
               perfect.add(ItemQuality.getQuality(quality.get(i), level));
           }
           else {
               radiant.add(ItemQuality.getQuality(quality.get(i), level));
           }
        }

        if(0 <= points && points <= 3){
            if(!bad.isEmpty()) {
                int index = random.nextInt(bad.size());
                chosenQuality = bad.get(index);
            }
        }
        else if (4 <= points && points <= 8)
        {
            if(!good.isEmpty()) {
                int index = random.nextInt(good.size());
                chosenQuality = good.get(index);
            }
        }
        else if (9 <= points && points <= 12)
        {
            if(!perfect.isEmpty()) {
                int index = random.nextInt(perfect.size());
                chosenQuality = perfect.get(index);
            }

        } else
        {
            if(!radiant.isEmpty())
            {
                int index = random.nextInt(radiant.size());
                chosenQuality = radiant.get(index);
            }
        }

        return chosenQuality;
    }


    public static ItemStack addQualityToItem(Item item, Quality quality, Level level){
        ItemStack selectedItem = new ItemStack(item);
        //Convert Chosen Item to a usable ItemStack

        Component current = selectedItem.getHoverName();
        Component name = Component.literal(quality.Title() + " ").append(current).withStyle(ChatFormatting.GREEN);
        selectedItem.set(DataComponents.ITEM_NAME, name);
        //Sets the Name of Item to include Quality's Name



        int qualityAttributes = getAttributeCount(selectedItem, quality);
        if(qualityAttributes == 1)
        {
            ItemAttributeModifiers baseStats = selectedItem.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
            selectedItem.set(DataComponents.ATTRIBUTE_MODIFIERS, sortedAttribute(selectedItem, quality, baseStats, 0));
        }
        else {
            for (int num = 0; num < qualityAttributes; num++) //Loops through the Qualities' attributes
            {
                ItemAttributeModifiers baseStats = selectedItem.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
                selectedItem.set(DataComponents.ATTRIBUTE_MODIFIERS, sortedAttribute(selectedItem, quality, baseStats, num));
            }
        }
        if(!Objects.equals(quality.Ability(), "")) //Checks if the Quality has an Ability and adds it!
        {
            selectedItem.set(ModifierComponents.ITEM_ABILITY, ItemQuality.getAbility(quality.Ability(), level));
        }

        if(quality.minPoints() >= 13 && Config.UnbreakableRadiant)
        {
            selectedItem.set(DataComponents.UNBREAKABLE,new Unbreakable(true));
        }
        else {
            selectedItem.set(DataComponents.MAX_DAMAGE, getDurabilityBonus(selectedItem,quality));
        }

        selectedItem.set(ForgottenItemComponents.QUALITY, quality);
        return selectedItem;
    }

    public static int getAttributeCount(ItemStack item, Quality quality)
    {
        if (item.is(ModTag.Items.WEAPONS))
        {
            return quality.AttackAttributes().size();
        }
        else if (item.is(ModTag.Items.TOOLS))
        {
            return quality.ToolAttributes().size();
        }
        else if (item.is(ModTag.Items.ARMOR))
        {
            return quality.ArmorAttributes().size();
        }
        else
        {
            return quality.OtherAttributes().size();
        }
    }

    public static int getDurabilityBonus(ItemStack item, Quality quality)
    {
        int baseDurability = item.getMaxDamage();
        if(0 <= quality.minPoints() && quality.maxPoints() <= 3){

            return (int) (baseDurability * Config.QualityDurability);
        }
        else if (4 <= quality.minPoints() && quality.maxPoints() <= 8)
        {
            return (int) (baseDurability * (Config.QualityDurability * 2));
        }
        else if (9 <= quality.minPoints() && quality.maxPoints() <= 12)
        {
            return (int) (baseDurability * (Config.QualityDurability * 3));
        } else if (13 <= quality.minPoints() && quality.maxPoints() <= 20)
        {
            return (int) (baseDurability * (Config.QualityDurability * 4));
        }
        return  baseDurability;
    }


    public static ItemAttributeModifiers sortedAttribute(ItemStack item, Quality quality, ItemAttributeModifiers current, int count)
    {
        if (item.is(ModTag.Items.WEAPONS))
        {
            ItemAttributeModifiers addToCurrent = current.withModifierAdded(
                    quality.AttackAttributes().get(count),
                    new AttributeModifier(
                            GenerateModifiers.createNewModifier("quality_modifier_tool", count),
                            quality.AttackValue(),
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    ),
                    EquipmentSlotGroup.MAINHAND
            );
            return addToCurrent;
        }
        else if (item.is(ModTag.Items.TOOLS))
        {
            ItemAttributeModifiers addToCurrent = current.withModifierAdded(
                    quality.ToolAttributes().get(count),
                    new AttributeModifier(
                            GenerateModifiers.createNewModifier("quality_modifier_tool", count),
                            quality.ToolValue(),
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
                                GenerateModifiers.createNewModifier("quality_defense_helmet", 0),
                                armor.getDefense(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                );
                ItemAttributeModifiers completed = defense.withModifierAdded(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("quality_toughness_helmet", 0),
                                armor.getToughness(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                );
                ItemAttributeModifiers addToCurrent = completed.withModifierAdded(
                        quality.ArmorAttributes().get(count),
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("quality_modifier_helmet", count),
                                quality.ArmorValue(),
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
                                GenerateModifiers.createNewModifier("quality_defense_chestplate", 0),
                                armor.getDefense(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                );
                ItemAttributeModifiers completed = defense.withModifierAdded(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("quality_toughness_chestplate", 0),
                                armor.getToughness(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                );
                ItemAttributeModifiers addToCurrent = completed.withModifierAdded(
                        quality.ArmorAttributes().get(count),
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("quality_modifier_chestplate", count),
                                quality.ArmorValue(),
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
                                GenerateModifiers.createNewModifier("quality_defense_leggings", 0),
                                armor.getDefense(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                );
                ItemAttributeModifiers completed = defense.withModifierAdded(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("quality_toughness_leggings", 0),
                                armor.getToughness(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                );
                ItemAttributeModifiers addToCurrent = completed.withModifierAdded(
                        quality.ArmorAttributes().get(count),
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("quality_modifier_leggings", count),
                                quality.ArmorValue(),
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
                                GenerateModifiers.createNewModifier("quality_defense_boots", 0),
                                armor.getDefense(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                );
                ItemAttributeModifiers completed = defense.withModifierAdded(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("quality_toughness_boots", 0),
                                armor.getToughness(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                );
                ItemAttributeModifiers addToCurrent = completed.withModifierAdded(
                        quality.ArmorAttributes().get(count),
                        new AttributeModifier(
                                GenerateModifiers.createNewModifier("quality_modifier_boots", count),
                                quality.ArmorValue(),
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
                    quality.OtherAttributes().get(count),
                    new AttributeModifier(
                            GenerateModifiers.createNewModifier("quality_modifier_tool", count),
                            quality.OtherValue(),
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    ),
                    EquipmentSlotGroup.MAINHAND
            );
            return addToCurrent;
        }

    }
}

