package cookie.valhalla.screens;

import cookie.valhalla.Valhalla;
import cookie.valhalla.screens.kettle.KettleScreenHandler;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public class ValhallaScreenHandlers {
    public static final ScreenHandlerType<KettleScreenHandler> KETTLE =
        Registry.register(
            Registries.SCREEN_HANDLER,
            Identifier.of(Valhalla.MOD_ID, "custom_crafting"),
            new ScreenHandlerType<>(KettleScreenHandler::new, FeatureFlags.VANILLA_FEATURES)
        );

    public static void register() {}
}
