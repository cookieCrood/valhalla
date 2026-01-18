package cookie.valhalla;

import cookie.valhalla.blocks.ValhallaBlocks;
import cookie.valhalla.entities.ValhallaBlockEntities;
import cookie.valhalla.entities.ValhallaEntities;
import cookie.valhalla.items.ValhallaItemGroup;
import cookie.valhalla.items.ValhallaItems;
import cookie.valhalla.screens.ValhallaScreenHandlers;
import net.fabricmc.api.ModInitializer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Valhalla implements ModInitializer {
    public static final String MOD_ID = "valhalla";
    public static final Logger LOGGER = LogManager.getLogger("Valhalla");

    @Override
    public void onInitialize() {
        ValhallaItems.register();
        ValhallaBlocks.register();
        ValhallaItemGroup.register();
        ValhallaEntities.register();
        ValhallaBlockEntities.register();
        ValhallaScreenHandlers.register();
    }
}
