package net.bytem0use.settled_dust.common.entities.egyptian;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class MummifiedKing extends Monster {

    protected MummifiedKing(EntityType<? extends MummifiedCorpse> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
    }

    @Override
    protected int getBaseExperienceReward(ServerLevel level) {
        return super.getBaseExperienceReward(level);
    }

    @Override
    protected boolean considersEntityAsAlly(Entity other) {
        return super.considersEntityAsAlly(other);
    }
}
