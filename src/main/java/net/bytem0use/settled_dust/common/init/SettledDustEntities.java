package net.bytem0use.settled_dust.common.init;

import net.bytem0use.settled_dust.SettledDust;
import net.bytem0use.settled_dust.common.entities.egyptian.MummifiedCorpse;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class SettledDustEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, SettledDust.MOD_ID);

    public static ResourceKey<EntityType<?>> MUMMIFIED_KEY = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.withDefaultNamespace("mummified_corpse"));

    public static final Supplier<EntityType<MummifiedCorpse>> MUMMIFIED_CORPSE =
            ENTITY_TYPES.register("mummified_corpse", () -> EntityType.Builder.of(MummifiedCorpse::new, MobCategory.CREATURE)
                    .sized(0.75f, 0.35f).build(MUMMIFIED_KEY));


    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
