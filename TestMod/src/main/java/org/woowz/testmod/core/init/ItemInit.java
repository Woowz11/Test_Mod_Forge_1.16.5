package org.woowz.testmod.core.init;

import net.minecraft.item.*;
import net.minecraftforge.common.ToolType;
import org.woowz.testmod.TestMod;

import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class ItemInit {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TestMod.MOD_ID);

    public static final RegistryObject<Item> SEX_ITEM = ITEMS.register("sex",
            ()-> new Item(new Item.Properties()
                    .tab(ItemGroup.TAB_MISC)));

    public static final RegistryObject<Item> GOVNO_ITEM = ITEMS.register("govno",
            ()-> new Item(new Item.Properties()
                    .tab(ItemGroup.TAB_MISC)
                    .fireResistant()
                    .rarity(Rarity.EPIC)
                    .stacksTo(4)
                    .food(new Food.Builder().nutrition(1000).saturationMod(1000).alwaysEat().build())));

    public static final RegistryObject<BlockItem> GOVNO_BLOCK = ITEMS.register("govno_block",()-> new BlockItem(BlockInit.GOVNO_BLOCK.get(),new Item.Properties().tab(ItemGroup.TAB_DECORATIONS)));

    public static final RegistryObject<BlockItem> RAND_BLOCK = ITEMS.register("rand_block",()-> new BlockItem(BlockInit.RAND_BLOCK.get(),new Item.Properties().tab(ItemGroup.TAB_DECORATIONS)));

    public static void TestGenerateItems(){
        for(int i = 0; i < 10; i++){
            Random rand = new Random();
            Item.Properties Item_ = new Item.Properties();

            /* Не горящий предмет */
            if(rand.nextInt(0, 101)>75){
                Item_ = Item_.fireResistant();
            }

            /* Макс стак предметов */
            Item_ = Item_.stacksTo(rand.nextInt(64));

            /* Добавить инструмент */
            if(rand.nextInt(0, 101)>50) {
                List<ToolType> tooltypes = new ArrayList<ToolType>(Arrays.asList(ToolType.AXE, ToolType.HOE, ToolType.PICKAXE, ToolType.SHOVEL));
                Item_ = Item_.addToolType(tooltypes.get(rand.nextInt(tooltypes.size())), rand.nextInt(5));
                Item_ = Item_.durability(rand.nextInt(2000));
            }

            /* Установка редкости */
            List<Rarity> raritys = new ArrayList<Rarity>(Arrays.asList(Rarity.COMMON,Rarity.RARE,Rarity.UNCOMMON,Rarity.EPIC));
            Item_ = Item_.rarity(raritys.get(rand.nextInt(raritys.size())));

            /* Инициализация */
            Item_ = Item_.tab(ItemGroup.TAB_MISC);
            final Item.Properties Item__ = Item_;
            ITEMS.register("item_generated_"+i,() -> new Item(Item__));
        }
    }
}
