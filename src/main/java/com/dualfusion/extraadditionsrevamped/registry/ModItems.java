package com.dualfusion.extraadditionsrevamped.registry;

import com.dualfusion.extraadditionsrevamped.ExtraAdditionsRevamped;
import com.dualfusion.extraadditionsrevamped.item.AmethystHammerItem;
import com.dualfusion.extraadditionsrevamped.item.CopperHammerItem;
import com.dualfusion.extraadditionsrevamped.item.FlattenedRottenFleshItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Items ported from upstream {@code net.mcreator.extraadditionsrevamped.init.ExtraAdditionsRevampedModItems}
 * (MCreator-generated 0.6.0): iron_rod, diamond_nugget, stone_stick, copper_hammer,
 * amethyst_hammer, flattened_rotten_flesh.
 *
 * <p>Registration order and ids are kept identical to upstream so that item ids
 * and the creative tab layout match the original distribution. The trivial
 * MCreator subclasses of plain items (IronRodItem, DiamondNuggetItem,
 * StoneStickItem) only applied default-equivalent properties
 * ({@code stacksTo(64).rarity(COMMON)}) and are flattened to plain items.</p>
 */
public final class ModItems {
    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(ExtraAdditionsRevamped.MOD_ID);

    public static final DeferredItem<Item> IRON_ROD = REGISTER.registerItem("iron_rod", Item::new);
    public static final DeferredItem<Item> DIAMOND_NUGGET = REGISTER.registerItem("diamond_nugget", Item::new);
    public static final DeferredItem<Item> STONE_STICK = REGISTER.registerItem("stone_stick", Item::new);
    public static final DeferredItem<Item> COPPER_HAMMER = REGISTER.registerItem("copper_hammer", CopperHammerItem::new);
    public static final DeferredItem<Item> AMETHYST_HAMMER = REGISTER.registerItem("amethyst_hammer", AmethystHammerItem::new);
    public static final DeferredItem<Item> FLATTENED_ROTTEN_FLESH =
        REGISTER.registerItem("flattened_rotten_flesh", FlattenedRottenFleshItem::new);

    private ModItems() {
    }
}
