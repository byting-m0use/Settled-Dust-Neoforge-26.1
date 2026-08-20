package net.bytem0use.settled_dust.mixin;

import net.minecraft.world.entity.monster.illager.SpellcasterIllager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({SpellcasterIllager.class})
public interface SpellCasterIllagerAccessWidener {

    public net.minecraft.world.entity.monster.illager.SpellcasterIllager.SpellcasterCastingSpellGoal;
}
