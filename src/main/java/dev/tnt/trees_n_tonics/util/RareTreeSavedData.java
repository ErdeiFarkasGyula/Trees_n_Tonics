package dev.tnt.trees_n_tonics.util;

import dev.tnt.trees_n_tonics.TnT;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.ArrayList;
import java.util.List;

public class RareTreeSavedData extends SavedData {
    private final List<BlockPos> treePositions = new ArrayList<>();
    private static final String NAME = TnT.MOD_ID + "_rare_tree_positions";

    public RareTreeSavedData() {}

    public static RareTreeSavedData load(CompoundTag tag) {
        RareTreeSavedData data = new RareTreeSavedData();
        ListTag listTag = tag.getList("Positions", Tag.TAG_COMPOUND);
        for (Tag t : listTag) {
            CompoundTag posTag = (CompoundTag) t;
            BlockPos pos = new BlockPos(
                    posTag.getInt("X"),
                    posTag.getInt("Y"),
                    posTag.getInt("Z")
            );
            data.treePositions.add(pos);
        }
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        ListTag listTag = new ListTag();
        for (BlockPos pos : treePositions) {
            CompoundTag posTag = new CompoundTag();
            posTag.putInt("X", pos.getX());
            posTag.putInt("Y", pos.getY());
            posTag.putInt("Z", pos.getZ());
            listTag.add(posTag);
        }
        tag.put("Positions", listTag);
        return tag;
    }

    public void addTreePosition(BlockPos pos) {
        treePositions.add(pos);
        setDirty();
    }

    public List<BlockPos> getTreePositions() {
        return treePositions;
    }

    public static RareTreeSavedData get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(
                RareTreeSavedData::load,
                RareTreeSavedData::new,
                NAME
        );
    }

}
