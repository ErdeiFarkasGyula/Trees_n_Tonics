package dev.tnt.trees_n_tonics.worldgen.feature;

import dev.tnt.trees_n_tonics.TnT;
import dev.tnt.trees_n_tonics.worldgen.feature.custom.RareTreeFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(ForgeRegistries.FEATURES, TnT.MOD_ID);

    public static final RegistryObject<RareTreeFeature> RARE_TREE = FEATURES.register("rare_tree",
            () -> new RareTreeFeature(TreeConfiguration.CODEC));

    public static void register(IEventBus eventBus) {
        FEATURES.register(eventBus);
    }

}
