package cookie.valhalla.client.lootTables;

import cookie.valhalla.blocks.ValhallaBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.registry.RegistryWrapper;
import java.util.concurrent.CompletableFuture;

public class ValhallaLootTableProvider extends FabricBlockLootTableProvider {
    public ValhallaLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ValhallaBlocks.KETTLE);
    }

    @Override
    public String getName() {
        return "Valhalla Loot Table Provider";
    }
}