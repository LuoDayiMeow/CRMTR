package org.luodayi.crmtr.init;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.luodayi.crmtr.Crmtr;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Crmtr.MODID);
    public static final RegistryObject<Item> RAW_MATERIAL =
            ITEMS.register("raw_material",
                    // 创建一个基础物品实例。
                    // 当前不添加任何特殊属性，仅用于演示注册流程，
                    // 后续章节中将作为工业处理单元的加工原料使用。
                    () -> new Item(new Item.Properties()));




    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
