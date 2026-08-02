package net.bytem0use.settled_dust.client.renderers;

import net.bytem0use.settled_dust.SettledDust;
import net.bytem0use.settled_dust.common.entities.egyptian.models.MummifiedCorpseModel;
import net.minecraft.client.model.monster.enderman.EndermanModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.state.EndermanRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

public class PosessionEyesLayer extends EyesLayer<MummifiedCorpseRenderState, MummifiedCorpseModel<MummifiedCorpseRenderState>> {
    private static final RenderType EYES = RenderTypes.eyes(Identifier.fromNamespaceAndPath(SettledDust.MOD_ID, "textures/entity/mummified_corpse/mummified_corpse_eye_glow.png"));

    public PosessionEyesLayer(RenderLayerParent<MummifiedCorpseRenderState, MummifiedCorpseModel<MummifiedCorpseRenderState>> renderer) {
        super(renderer);
    }

    @Override
    public RenderType renderType() {
        return EYES;
    }
}
