package net.bytem0use.settled_dust.common.init;

import net.bytem0use.settled_dust.SettledDust;
import net.bytem0use.settled_dust.common.effect.DeteriorationEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SettledDustEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, SettledDust.MOD_ID);

    public static final Holder<MobEffect> DETERIORATION_EFFECT;

    static {
        DETERIORATION_EFFECT = MOB_EFFECTS.register("deteriorate",
                () -> new DeteriorationEffect(MobEffectCategory.HARMFUL, 0xd95218).addAttributeModifier(Attributes.ATTACK_DAMAGE, Identifier.withDefaultNamespace("effect.slowness"), -0.1F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL).addAttributeModifier(Attributes.ATTACK_SPEED, Identifier.withDefaultNamespace("effect.mining_fatigue"), -0.1F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
    }


    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }
}
