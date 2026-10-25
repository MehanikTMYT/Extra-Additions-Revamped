package com.dualfusion.extraadditionsrevamped.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

/**
 * Flattened Rotten Flesh - port of upstream
 * {@code net.mcreator.extraadditionsrevamped.item.FlattenedRottenFleshItem}.
 *
 * <p>Upstream food builder: {@code nutrition(-4).saturationModifier(-0.3F)}
 * (edible only when hungry, not always edible). On Minecraft 26.1.2
 * {@link FoodProperties} stores the final saturation value instead of the
 * modifier, so the port stores the value the original produced at runtime:
 * {@code saturationByModifier(-4, -0.3) = -4 * -0.3 * 2 = 2.4}. Behavior is
 * identical to 1.21.1: -4 food points, +2.4 saturation (clamped to the food bar).</p>
 */
public class FlattenedRottenFleshItem extends Item {
    public FlattenedRottenFleshItem(Item.Properties properties) {
        super(properties
            .stacksTo(64)
            .rarity(Rarity.COMMON)
            .food(new FoodProperties(-4, 2.4F, false)));
    }
}
