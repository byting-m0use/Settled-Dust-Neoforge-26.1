package net.bytem0use.settled_dust.common.init;

import net.bytem0use.settled_dust.SettledDust;
import net.bytem0use.settled_dust.common.entities.egyptian.MummifiedCorpse;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class SettledDustEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, SettledDust.MOD_ID);

    public static final Supplier<EntityType<MummifiedCorpse>> Mummified_Corpse =
            ENTITIES.register("mummified_corpse", () -> EntityType.Builder.of(MummifiedCorpse::new, MobCategory.MONSTER)
                    .sized(3f, 3.5f).build("mummified_corpse"));


    public static void register(IEventBus eventBus) {
        ENTITIES.register(eventBus);
    }
}
