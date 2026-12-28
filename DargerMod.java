package dev.darger;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DargerMod implements ModInitializer {
    public static final String MOD_ID = "darger";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item DARGER_CORE = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "darger_core"),
            new Item(new Item.Settings().maxCount(1))
    );

    @Override
    public void onInitialize() {
        LOGGER.info("Darger initialized. Darger Core registered.");
    }
}
