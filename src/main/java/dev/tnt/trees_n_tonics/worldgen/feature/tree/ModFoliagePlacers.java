package dev.tnt.trees_n_tonics.worldgen.feature.tree;

import dev.tnt.trees_n_tonics.TnT;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModFoliagePlacers {
    public static final DeferredRegister<FoliagePlacerType<?>> FOLIAGE_PLACERS =
            DeferredRegister.create(Registries.FOLIAGE_PLACER_TYPE, TnT.MOD_ID);

    public static final RegistryObject<FoliagePlacerType<HickoryTreeFoliagePlacer>> HICKORY_FOLIAGE_PLACER =
            FOLIAGE_PLACERS.register("hickory_foliage_placer", () -> new FoliagePlacerType<>(HickoryTreeFoliagePlacer.CODEC));
    public static final RegistryObject<FoliagePlacerType<HickoryTreeFoliagePlacer>> SUBSTILIUM_STICK_MUSHROOM_FOLIAGE_PLACER =
            FOLIAGE_PLACERS.register("substilium_stick_mushroom_foliage_placer", () -> new FoliagePlacerType<>(HickoryTreeFoliagePlacer.CODEC));

    public static void register(IEventBus eventBus) {
        FOLIAGE_PLACERS.register(eventBus);
    }
}