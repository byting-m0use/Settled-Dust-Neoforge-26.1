package net.bytem0use.settled_dust.client.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.bytem0use.settled_dust.SettledDust;
import net.bytem0use.settled_dust.common.entities.egyptian.MummifiedCorpse;
import net.bytem0use.settled_dust.common.entities.egyptian.models.MummifiedCorpseModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EnderEyesLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;

public class MummifiedCorpseRenderer extends MobRenderer<MummifiedCorpse, MummifiedCorpseRenderState, MummifiedCorpseModel<MummifiedCorpseRenderState>> {

    public MummifiedCorpseRenderer(EntityRendererProvider.Context context) {
        super(context, new MummifiedCorpseModel(context.bakeLayer(MummifiedCorpseModel.LAYER_LOCATION)), 0.25f);
        this.addLayer(new PosessionEyesLayer(this));
    }

    @Override
    public MummifiedCorpseRenderState createRenderState() {
        return new MummifiedCorpseRenderState();
    }

    @Override
    public void extractRenderState(MummifiedCorpse entity, MummifiedCorpseRenderState reusedState, float partialTick) {
        super.extractRenderState(entity, reusedState, partialTick);
        reusedState.idleAnimationState.copyFrom(entity.idleAnimationState);
    }

    @Override
    public void submit(MummifiedCorpseRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        super.submit(state, poseStack, submitNodeCollector, camera);
    }

    @Override
    public Identifier getTextureLocation(MummifiedCorpseRenderState state) {
        return Identifier.fromNamespaceAndPath(SettledDust.MOD_ID, "textures/entity/mummified_corpse/mummified_corpse_texture.png");
    }
}
