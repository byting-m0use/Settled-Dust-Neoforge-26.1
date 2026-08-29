package net.bytem0use.settled_dust;

import net.bytem0use.settled_dust.client.renderers.MummifiedCorpseRenderer;
import net.bytem0use.settled_dust.common.entities.egyptian.MummifiedCorpse;
import net.bytem0use.settled_dust.common.init.*;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(SettledDust.MOD_ID)
public class SettledDust {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "sd";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    public SettledDust(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        NeoForge.EVENT_BUS.register(this);

        SettledDustBlocks.register(modEventBus);

        SettledDustEffects.register(modEventBus);

        SettledDustItems.register(modEventBus);

        SettledDustEntities.register(modEventBus);

        SettledDustParticles.register(modEventBus);

        SettledDustBlockEntities.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(this::createAttributes);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void createAttributes(EntityAttributeCreationEvent event) {
        event.put(SettledDustEntities.MUMMIFIED_CORPSE.get(), MummifiedCorpse.createAttributes().build());
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
        }

        if(event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(SettledDustBlocks.CREEPER_SANDSTONE_ENGRAVINGS);
            event.accept(SettledDustBlocks.ENDERMAN_SANDSTONE_ENGRAVINGS);
            event.accept(SettledDustBlocks.ZOMBIE_SANDSTONE_ENGRAVINGS);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }
}
