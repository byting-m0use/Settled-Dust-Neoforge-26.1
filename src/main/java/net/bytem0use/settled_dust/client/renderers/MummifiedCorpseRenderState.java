package net.bytem0use.settled_dust.client.renderers;

import net.bytem0use.settled_dust.common.entities.MummifiedCorpseVariant;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class MummifiedCorpseRenderState extends LivingEntityRenderState {
    public final AnimationState idleAnimationState = new AnimationState();
    public MummifiedCorpseVariant variant;
}
