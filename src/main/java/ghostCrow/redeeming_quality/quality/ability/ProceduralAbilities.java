package ghostCrow.redeeming_quality.quality.ability;

import com.mojang.logging.LogUtils;
import ghostCrow.redeeming_quality.Redeeming_quality;
import ghostCrow.redeeming_quality.component.ModifierComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingDestroyBlockEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import org.slf4j.Logger;

import java.util.Objects;


@EventBusSubscriber(modid = Redeeming_quality.MODID, value = Dist.CLIENT)
public class ProceduralAbilities {
    private static final Logger LOGGER = LogUtils.getLogger();

    @SubscribeEvent
    public static void proceduralToolBreakBlockEvent(BlockEvent.BreakEvent event)
    {
        Entity breaker = event.getPlayer();
        BlockPos blockPos = event.getPos();
        if(breaker instanceof Player player)
        {
            ItemStack Helditem = player.getMainHandItem();
            if (Helditem.has(ModifierComponents.ITEM_ABILITY))
            {
                if(Objects.equals(Helditem.get(ModifierComponents.ITEM_ABILITY).Event(), "OnBlockBreak"))
                {
                    if(Objects.equals(Helditem.get(ModifierComponents.ITEM_ABILITY).Title(), "Roots"))
                    {
                        if(player.position().y <= 60)
                        {
                            int rootBonus = Mth.abs((int)((int)player.position().y - 60) /10);
                            Helditem.hurtAndBreak(-rootBonus, player, EquipmentSlot.MAINHAND);
                        }

                    }
                }

            }
        }
    }


    @SubscribeEvent
    public static void proceduralToolAttackEvent(LivingDamageEvent.Pre event)
    {
        Entity target = event.getEntity();
        Entity attacker = event.getSource().getEntity();
    }

    @SubscribeEvent
    public static void proceduralEntityAttackedEvent(LivingDamageEvent.Pre event)
    {
        Entity target = event.getEntity();
        Entity attacker = event.getSource().getEntity();

    }



}
