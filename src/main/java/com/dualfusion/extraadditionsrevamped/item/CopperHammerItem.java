package com.dualfusion.extraadditionsrevamped.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

/**
 * Copper Hammer - port of upstream {@code net.mcreator.extraadditionsrevamped.item.CopperHammerItem}.
 * Stats and behavior are documented in {@link HammerItem}.
 */
public class CopperHammerItem extends HammerItem {
    public CopperHammerItem(Item.Properties properties) {
        super(copperMaterial(), properties);
    }
}
