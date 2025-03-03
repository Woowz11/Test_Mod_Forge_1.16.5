package org.woowz.testmod;

import net.minecraftforge.fml.common.registry.GameRegistry;

import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraft.client.renderer.RenderSkyboxCube;
import net.minecraft.util.ResourceLocation;

public class Test {
    public static void Test(){
        MainMenuScreen.RenderSkyboxCube = new RenderSkyboxCube(new ResourceLocation("textures/gui/title/background/panorama"));

    }

}
