package org.woowz.testmod;

import net.minecraft.block.Block;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import org.woowz.testmod.core.init.BlockInit;
import org.woowz.testmod.core.init.ItemInit;

import java.util.logging.LogManager;

@Mod("testmod")
public class TestMod {
    public static final LogManager LOGGER = LogManager.getLogManager();
    public static final String MOD_ID = "testmod";

    public TestMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        bus.addListener(this::setup);
        BlockInit.BLOCKS.register(bus);
        BlockInit.init();
        //ItemInit.TestGenerateItems();
        ItemInit.ITEMS.register(bus);

        Test.Test();

        MinecraftForge.EVENT_BUS.register(this);
    }

    private void setup(final FMLCommonSetupEvent event){

    }

    @SubscribeEvent
    public void pickupItem(EntityItemPickupEvent event){
        System.out.println("Item ["+event.getItem().getScoreboardName()+"] picked up!");
    }
}
