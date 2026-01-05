package cookie.valhalla;

import cookie.valhalla.items.ValhallaItemGroup;
import cookie.valhalla.items.ValhallaItems;
import net.fabricmc.api.ModInitializer;

public class Valhalla implements ModInitializer {
    public static final String MOD_ID = "valhalla";

    @Override
    public void onInitialize() {
        ValhallaItems.register();
        ValhallaItemGroup.register();
    }
}
