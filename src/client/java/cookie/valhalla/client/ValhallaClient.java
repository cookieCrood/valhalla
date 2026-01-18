package cookie.valhalla.client;

import cookie.valhalla.client.renderers.MjolnirRenderer;
import cookie.valhalla.client.screens.KettleScreen;
import cookie.valhalla.entities.ValhallaEntities;
import cookie.valhalla.screens.ValhallaScreenHandlers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.gui.screen.ingame.HandledScreens;

public class ValhallaClient implements ClientModInitializer {
    public static final String MOD_ID = "valhalla";

    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(
            ValhallaEntities.MJOLNIR,
            MjolnirRenderer::new
        );

        HandledScreens.register(
            ValhallaScreenHandlers.KETTLE,
            KettleScreen::new
        );
    }
}
