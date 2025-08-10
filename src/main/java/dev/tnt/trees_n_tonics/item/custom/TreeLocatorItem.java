package dev.tnt.trees_n_tonics.item.custom;

import dev.tnt.trees_n_tonics.util.RareTreeLocator;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TreeLocatorItem extends Item {
    public TreeLocatorItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pUsedHand) {
        RareTreeLocator.locate(pLevel, pPlayer);
        return InteractionResultHolder.success(pPlayer.getItemInHand(pUsedHand));
    }
}
