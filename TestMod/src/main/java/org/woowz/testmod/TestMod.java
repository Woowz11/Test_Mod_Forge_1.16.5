package org.woowz.testmod;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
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

        

        MinecraftForge.EVENT_BUS.register(this);
    }

    private void setup(final FMLCommonSetupEvent event){

    }
}
