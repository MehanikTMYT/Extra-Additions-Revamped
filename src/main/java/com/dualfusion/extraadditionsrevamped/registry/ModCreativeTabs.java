package com.dualfusion.extraadditionsrevamped.registry;

import com.dualfusion.extraadditionsrevamped.ExtraAdditionsRevamped;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Creative tab ported from upstream {@code net.mcreator.extraadditionsrevamped.init.ExtraAdditionsRevampedModTabs}:
 * one tab {@code extra_additions_revamped:extra_additions_revamped} titled
 * {@code item_group.extra_additions_revamped.extra_additions_revamped} ("Extra Additions Revamped"),
 * iconed with the amethyst hammer, listing the six items in the upstream order.
 */
public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTER =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ExtraAdditionsRevamped.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXTRA_ADDITIONS_REVAMPED =
        REGISTER.register(
            "extra_additions_revamped",
            () -> CreativeModeTab.builder()
                .title(Component.translatable("item_group.extra_additions_revamped.extra_additions_revamped"))
                .icon(() -> new ItemStack(ModItems.AMETHYST_HAMMER.get()))
                .displayItems((parameters, tabData) -> {
                    tabData.accept(ModItems.IRON_ROD.get());
                    tabData.accept(ModItems.DIAMOND_NUGGET.get());
                    tabData.accept(ModItems.STONE_STICK.get());
                    tabData.accept(ModItems.COPPER_HAMMER.get());
                    tabData.accept(ModItems.AMETHYST_HAMMER.get());
                    tabData.accept(ModItems.FLATTENED_ROTTEN_FLESH.get());
                })
                .build()
        );

    private ModCreativeTabs() {
    }
}
