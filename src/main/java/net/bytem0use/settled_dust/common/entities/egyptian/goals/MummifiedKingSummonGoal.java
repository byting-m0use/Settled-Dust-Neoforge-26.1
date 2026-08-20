package net.bytem0use.settled_dust.common.entities.egyptian.goals;

import net.bytem0use.settled_dust.common.entities.egyptian.MummifiedKing;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.illager.SpellcasterIllager;

import java.util.Objects;

public abstract class MummifiedKingSummonGoal extends Goal {

    protected MummifiedKingSummonGoal() {
        Objects.requireNonNull(MummifiedKing.class);
        super();
    }

    @Override
    public boolean canUse() {
        LivingEntity target = MummifiedKing.getTarget();
        if (target == null || !target.isAlive()) {
            return false;
        } else {
            return MummifiedKing.isCastingSpell() ? false : MummifiedKing.tickCount >= this.nextAttackTickCount;
        }
    }


}
