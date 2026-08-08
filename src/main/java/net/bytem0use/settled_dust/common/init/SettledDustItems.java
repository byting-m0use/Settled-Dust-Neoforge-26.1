package net.bytem0use.settled_dust.common.init;

import net.bytem0use.settled_dust.SettledDust;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SettledDustItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SettledDust.MOD_ID);

    //Ancient Egyptian Section of Items
    //public static final DeferredItem<Item> TOTEM_OF_THE_MOON;
    //public static final DeferredItem<Item> TOTEM_OF_THE_SUN;
    public static final DeferredItem<Item> UNDEAD_HEART;
    //public static final DeferredItem<Item> DUST_OF_THE_ANCIENT;

    static {
        //TOTEM_OF_THE_MOON = ITEMS.registerSimpleItem("totem_of_the_moon");
        //TOTEM_OF_THE_SUN = ITEMS.registerSimpleItem("totem_of_the_sun");
        UNDEAD_HEART = ITEMS.registerSimpleItem("undead_heart");
        //DUST_OF_THE_ANCIENT = ITEMS.registerSimpleItem("dust_of_the_ancient");
    }


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
