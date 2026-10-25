package com.dualfusion.extraadditionsrevamped.item;

import com.dualfusion.extraadditionsrevamped.ExtraAdditionsRevamped;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.ToolMaterial;
import org.jspecify.annotations.Nullable;

/**
 * Base for the two ported hammer tools (copper, amethyst).
 *
 * <p>Upstream (MCreator 0.6.0) generated this shape as {@code extends AxeItem}
 * with an inline {@code Tier}: durability 200 (copper) / 1000 (amethyst),
 * mining speed 4.0, attack damage baseline 3.0 (+0 tier bonus), attack speed
 * baseline -3.0 (net 1.0), enchantment value 2, and a crafting remainder that
 * keeps the hammer with one extra damage and expires it at max damage.</p>
 *
 * <p>On Minecraft 26.1.2 {@code Tier} is gone; the material is expressed with
 * {@link ToolMaterial} applied through the vanilla {@link AxeItem} constructor
 * ({@code properties.axe(...)}) so the hammers mine axe-mineable blocks like a
 * vanilla axe of the same tier. The-port material repair tag matches the
 * upstream repair ingredient (copper ingot / amethyst shard); see
 * LICENSE_AUDIT notes and PORT_NOTES for the deliberate modernisations.</p>
 */
public abstract class HammerItem extends AxeItem {
    /** Upstream {@code DiggerItem.createAttributes(tier, 3.0F, -3.0F)}. */
    private static final float ATTACK_DAMAGE_BASELINE = 3.0F;
    private static final float ATTACK_SPEED_BASELINE = -3.0F;
    /** Upstream inline Tier mining speed. */
    private static final float MINING_SPEED = 4.0F;
    /** Upstream inline Tier enchantment value. */
    private static final int ENCHANTMENT_VALUE = 2;

    protected HammerItem(ToolMaterial material, Item.Properties properties) {
        // The handed-in properties carry the registration id (setId); the vanilla
        // AxeItem constructor applies the material on top of them.
        super(material, ATTACK_DAMAGE_BASELINE, ATTACK_SPEED_BASELINE, properties);
    }

    /**
     * Hammers survive crafting with one point of extra damage, as upstream:
     * the tool is replaced by a damaged copy and disappears once the damage
     * reaches its maximum durability.
     */
    @Override
    public @Nullable ItemStackTemplate getCraftingRemainder(ItemInstance instance) {
        int maxDamage = instance.getOrDefault(DataComponents.MAX_DAMAGE, 0);
        int nextDamage = instance.getOrDefault(DataComponents.DAMAGE, 0) + 1;
        if (maxDamage <= 0 || nextDamage >= maxDamage) {
            return null;
        }
        // Preserve names, enchantments, custom data and explicitly removed defaults.
        DataComponentPatch.Builder remainder = DataComponentPatch.builder();
        for (DataComponentType<?> type : BuiltInRegistries.DATA_COMPONENT_TYPE) {
            var component = instance.getTyped(type);
            if (component != null) {
                remainder.set(component);
            } else if (instance.typeHolder().value().components().has(type)) {
                remainder.remove(type);
            }
        }
        DataComponentPatch patch = remainder.set(DataComponents.DAMAGE, nextDamage).build();
        return new ItemStackTemplate(instance.typeHolder(), 1, patch);
    }

    /** Copper-tier hammer material (upstream: uses 200, wrong for iron-tool tier). */
    public static ToolMaterial copperMaterial() {
        return new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            200,
            MINING_SPEED,
            0.0F,
            ENCHANTMENT_VALUE,
            TagKey.create(Registries.ITEM, ExtraAdditionsRevamped.id("copper_hammer_repair_items"))
        );
    }

    /** Amethyst-tier hammer material (upstream: uses 1000, wrong for diamond-tool tier). */
    public static ToolMaterial amethystMaterial() {
        return new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            1000,
            MINING_SPEED,
            0.0F,
            ENCHANTMENT_VALUE,
            TagKey.create(Registries.ITEM, ExtraAdditionsRevamped.id("amethyst_hammer_repair_items"))
        );
    }
}
