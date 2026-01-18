package cookie.valhalla.client.recipes;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import cookie.valhalla.items.ValhallaItems;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;

public class ValhallaRecipeProvider extends FabricRecipeProvider {
    public ValhallaRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup registryLookup, RecipeExporter exporter) {
        return new RecipeGenerator(registryLookup, exporter) {
            @Override
            public void generate() {
                RegistryWrapper.Impl<Item> itemLookup = registries.getOrThrow(RegistryKeys.ITEM);

                createShaped(RecipeCategory.MISC, ValhallaItems.RUNESTONE, 3)
                    .pattern("AAA")
                    .pattern("BCB")
                    .pattern("AAA")

                    .input('A', Items.COBBLED_DEEPSLATE)
                    .input('B', Items.LAPIS_LAZULI)
                    .input('C', Items.DIAMOND)

                    .criterion(hasItem(Items.DIAMOND), conditionsFromItem(Items.DIAMOND))
                    .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ValhallaItems.FLASK, 1)
                    .pattern(" A ")
                    .pattern("B B")
                    .pattern("BBB")

                    .input('A', ValhallaItems.RUNESTONE)
                    .input('B', Items.GLASS)

                    .criterion(hasItem(ValhallaItems.RUNESTONE), conditionsFromItem(ValhallaItems.RUNESTONE))
                    .offerTo(exporter);

            }
        };
    }

    @Override
    public String getName() {
        return "Valhalla Recipe Provider";
    }
}