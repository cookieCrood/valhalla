package cookie.valhalla.client;

import cookie.valhalla.client.advancements.ValhallaAdvancementProvider;
import cookie.valhalla.client.lootTables.ValhallaLootTableProvider;
import cookie.valhalla.client.models.ValhallaModelProvider;
import cookie.valhalla.client.recipes.ValhallaRecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class ValhallaDataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(ValhallaAdvancementProvider::new);
        pack.addProvider(ValhallaRecipeProvider::new);
        pack.addProvider(ValhallaModelProvider::new);
        pack.addProvider(ValhallaLootTableProvider::new);
    }
}
