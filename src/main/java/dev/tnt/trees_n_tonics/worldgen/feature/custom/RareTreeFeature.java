package dev.tnt.trees_n_tonics.worldgen.feature.custom;

import com.mojang.serialization.Codec;
import dev.tnt.trees_n_tonics.util.RareTreeSavedData;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;

public class RareTreeFeature extends TreeFeature {
    public RareTreeFeature(Codec<TreeConfiguration> pCodec) {
        super(pCodec);
    }

    @Override
    public boolean place(TreeConfiguration pConfig, WorldGenLevel pLevel, ChunkGenerator pChunkGenerator, RandomSource pRandom, BlockPos pOrigin) {
        boolean placed = super.place(pConfig, pLevel, pChunkGenerator, pRandom, pOrigin);
        if (placed) {
            RareTreeSavedData.get(pLevel.getLevel()).addTreePosition(pOrigin);
        }
        return placed;
    }
}
