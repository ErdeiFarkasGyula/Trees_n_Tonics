package dev.tnt.trees_n_tonics.util;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.Comparator;
import java.util.List;

public class RareTreeLocator {
    public static void locate(Level level, Player player) {
        if (level instanceof ServerLevel serverLevel) {
            RareTreeSavedData data = RareTreeSavedData.get(serverLevel);
            List<BlockPos> trees = data.getTreePositions();

            BlockPos nearest = trees.stream()
                    .min(Comparator.comparingDouble(pos -> pos.distSqr(player.blockPosition())))
                    .orElse(null);

            if (nearest != null) {
                player.sendSystemMessage(Component.translatable("trees_n_tonics.locator.tree_found").append(": ").append(nearest.toString()));
            } else {
                player.sendSystemMessage(Component.translatable("trees_n_tonics.locator.no_trees_found"));
            }
        }
    }
}
