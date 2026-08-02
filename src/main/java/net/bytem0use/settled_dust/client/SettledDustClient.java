package net.bytem0use.settled_dust.client;

import net.bytem0use.settled_dust.SettledDust;
import net.bytem0use.settled_dust.client.renderers.MummifiedCorpseRenderer;
import net.bytem0use.settled_dust.common.entities.egyptian.models.MummifiedCorpseModel;
import net.bytem0use.settled_dust.common.init.SettledDustEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = SettledDust.MOD_ID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = SettledDust.MOD_ID, value = Dist.CLIENT)
public class SettledDustClient {
    public SettledDustClient(ModContainer container, IEventBus modEventBus) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

        modEventBus.addListener(this::registerRenderers);
        modEventBus.addListener(this::registerLayers);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
    }

    private void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(SettledDustEntities.MUMMIFIED_CORPSE.get(), MummifiedCorpseRenderer::new);
    }


    public void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(MummifiedCorpseModel.LAYER_LOCATION, MummifiedCorpseModel::createBodyLayer);
    }
}
