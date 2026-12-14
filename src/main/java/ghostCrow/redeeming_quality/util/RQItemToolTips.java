package ghostCrow.redeeming_quality.util;


import ghostCrow.redeeming_quality.component.ModifierComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import org.apache.commons.lang3.StringUtils;

@EventBusSubscriber(modid = "redeeming_quality", value = Dist.CLIENT)
public class RQItemToolTips {

    @SubscribeEvent
    public static void OnItemToolTip(ItemTooltipEvent event)
    {
        ItemStack item = event.getItemStack();

        if(item.has(ModifierComponents.AMETHYST_IMBUED))
        {
            int amethystLevel = item.get(ModifierComponents.AMETHYST_IMBUED);
            event.getToolTip()
                    .add(
                            Component.literal("Amethyst Imbued: " + amethystLevel)
                                    .withStyle(ChatFormatting.DARK_PURPLE)
                    );
        }
        if(item.has(ModifierComponents.ITEM_ABILITY))
        {
            String AbilityTitle = item.get(ModifierComponents.ITEM_ABILITY).Title();
            event.getToolTip()
                    .add(
                            Component.literal("Ability " + AbilityTitle)
                                    .withStyle(ChatFormatting.BLUE)
                    );
        }
        if(item.has(ModifierComponents.REFINEMENTS))
        {
            for (int i = 0; i < item.get(ModifierComponents.REFINEMENTS).size(); i++) {
                ItemStack source = item.get(ModifierComponents.REFINEMENTS).get(i);
               int Amethyst = 0;
               if(item.get(ModifierComponents.REFINEMENTS).get(i).has(ModifierComponents.AMETHYST_IMBUED))
               { Amethyst = item.get(ModifierComponents.REFINEMENTS).get(i).get(ModifierComponents.AMETHYST_IMBUED);}


                String sourceItem = source.getItem().toString();
                String name = StringUtils.substringAfter(sourceItem, ":");
                String itemName = name.replace("_", " ").toUpperCase();
                if (Amethyst != 0)
                {
                    String imbuedLine = Amethyst + " Times imbued " + itemName;
                    event.getToolTip()
                            .add(
                                    Component.literal(imbuedLine)
                                            .withStyle(ChatFormatting.BLUE)
                            );
                }
                else {
                    event.getToolTip()
                            .add(
                                    Component.literal("Refined With " + itemName)
                                            .withStyle(ChatFormatting.BLUE)
                            );
                }
            }
        }

    }


}
