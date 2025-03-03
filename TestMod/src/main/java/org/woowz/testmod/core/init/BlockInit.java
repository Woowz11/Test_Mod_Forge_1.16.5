package org.woowz.testmod.core.init;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import org.woowz.testmod.TestMod;
import org.woowz.testmod.blocks.RandBlock;

import java.util.function.Supplier;

public class BlockInit {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, TestMod.MOD_ID);

    public static final RegistryObject<Block> GOVNO_BLOCK = BLOCKS.register("govno_block", ()-> new Block(AbstractBlock.Properties.of(Material.DIRT).harvestTool(ToolType.SHOVEL).jumpFactor(0.5f).speedFactor(0.5f).sound(SoundType.SLIME_BLOCK)));

    public static final RegistryObject<Block> RAND_BLOCK = BlockInit.BLOCKS.register("rand_block", RandBlock::new);

    public static void init() {

    }
}
