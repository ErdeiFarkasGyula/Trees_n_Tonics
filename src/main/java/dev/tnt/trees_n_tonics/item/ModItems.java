package dev.tnt.trees_n_tonics.item;

import dev.tnt.trees_n_tonics.TnT;
import dev.tnt.trees_n_tonics.item.custom.TreeLocatorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TnT.MOD_ID);

    public static final RegistryObject<Item> TREE_LOCATOR = ITEMS.register("tree_locator",
            () -> new TreeLocatorItem(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
