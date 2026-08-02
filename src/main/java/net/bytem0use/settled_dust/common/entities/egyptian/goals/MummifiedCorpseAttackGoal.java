package net.bytem0use.settled_dust.common.entities.egyptian.goals;

import net.bytem0use.settled_dust.common.entities.egyptian.MummifiedCorpse;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class MummifiedCorpseAttackGoal extends MeleeAttackGoal {
    private final MummifiedCorpse corpse;

    public MummifiedCorpseAttackGoal(MummifiedCorpse corpse, double speedModifier, boolean followingTargetEvenIfNotSeen) {
        super(corpse, speedModifier, followingTargetEvenIfNotSeen);
        this.corpse = corpse;
    }

    @Override
    public void start() {
        super.start();
    }

    @Override
    public void stop() {
        super.stop();
        this.corpse.setAggressive(false);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getTicksUntilNextAttack() < this.getAttackInterval() / 2) {
            this.corpse.setAggressive(true);
        } else {
            this.corpse.setAggressive(false);
        }
    }
}
