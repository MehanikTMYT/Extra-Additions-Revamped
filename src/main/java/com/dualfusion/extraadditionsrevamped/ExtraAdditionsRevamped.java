package com.dualfusion.extraadditionsrevamped;

import com.dualfusion.extraadditionsrevamped.registry.ModCreativeTabs;
import com.dualfusion.extraadditionsrevamped.registry.ModItems;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Extra Additions Revamped - Minecraft 26.1.2 / NeoForge 26.1.2 port.
 *
 * <p>Port of the MCreator-generated 0.6.0 distribution (Modrinth, MIT).
 * The original network/tick template plumbing has no registered payloads and
 * no queued work and is intentionally not carried over; the port is
 * registry + data + assets only.</p>
 *
 * <p>Optional mod compatibility (MineColonies rack recipe) is data level only,
 * gated by {@code neoforge:registered} conditions.</p>
 */
@Mod(ExtraAdditionsRevamped.MOD_ID)
public final class ExtraAdditionsRevamped {
    public static final String MOD_ID = "extra_additions_revamped";
    private static final Logger LOGGER = LoggerFactory.getLogger("Extra Additions Revamped");

    public ExtraAdditionsRevamped(IEventBus modEventBus) {
        ModItems.REGISTER.register(modEventBus);
        ModCreativeTabs.REGISTER.register(modEventBus);
        LOGGER.info("Extra Additions Revamped {}: ported mod loaded (assets/data port of upstream 0.6.0)", MOD_ID);
    }

    /** Namespaced identifier helper for this mod. */
    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
