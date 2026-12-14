package ghostCrow.redeeming_quality.quality.ability;


import com.mojang.logging.LogUtils;
import ghostCrow.redeeming_quality.Redeeming_quality;
import ghostCrow.redeeming_quality.component.ModifierComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import org.slf4j.Logger;

import java.awt.event.ItemEvent;
import java.util.Objects;

@EventBusSubscriber(modid = Redeeming_quality.MODID, value = Dist.CLIENT)
public class RedeemingAbilities {
    private static final Logger LOGGER = LogUtils.getLogger();

    @SubscribeEvent
    public static void LivingWoodRepair(PlayerInteractEvent.LeftClickEmpty event)
    {
        Entity user = event.getEntity();
        if(user instanceof Player player)
        {
            if(player.getMainHandItem().has(ModifierComponents.ITEM_ABILITY)) {
                if (Objects.equals(player.getMainHandItem().get(ModifierComponents.ITEM_ABILITY).Title(), "Living Wood")) {
                    LOGGER.info("USED ITEM WITH LIVING WOOD!");
                    //Current Ability plan? Left-Clicking with an item will summon a Sun,
                    // which will increase health regen and attack nearby enemies
                    //This will put a 10-second cooldown on the item along with starting an internal cooldown
                }
            }
            if(player.getMainHandItem().has(ModifierComponents.ITEM_ABILITY)) {
                if (Objects.equals(player.getMainHandItem().get(ModifierComponents.ITEM_ABILITY).Title(), "Shattering Gem")) {
                    LOGGER.info("USED ITEM WITH SHATTERING GEM!");
                    //Current Ability plan? Attacking or being attacked by an enemy will shoot out crystal shards 
                }
            }
        }

    }

}
