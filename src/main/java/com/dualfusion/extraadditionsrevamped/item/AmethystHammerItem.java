package com.dualfusion.extraadditionsrevamped.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

/**
 * Amethyst Hammer - port of upstream {@code net.mcreator.extraadditionsrevamped.item.AmethystHammerItem}.
 * Stats and behavior are documented in {@link HammerItem}.
 */
public class AmethystHammerItem extends HammerItem {
    public AmethystHammerItem(Item.Properties properties) {
        super(amethystMaterial(), properties);
    }
}
