package cookie.valhalla.client.advancements;

import cookie.valhalla.Valhalla;
import cookie.valhalla.items.ValhallaItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.AdvancementFrame;
import net.minecraft.advancement.AdvancementRewards;
import net.minecraft.advancement.criterion.InventoryChangedCriterion;
import net.minecraft.recipe.Recipe;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ValhallaAdvancementProvider extends FabricAdvancementProvider {
    public ValhallaAdvancementProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(RegistryWrapper.WrapperLookup wrapperLookup, Consumer<AdvancementEntry> consumer) {
        RegistryKey<Recipe<?>> RUNESTONE_RECIPE = RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(Valhalla.MOD_ID, "runestone"));

        AdvancementEntry runestone = Advancement.Builder.create()
            .display(
                ValhallaItems.RUNESTONE,
                Text.literal("Valhalla"),
                Text.literal("Obtain a Runestone"),
                Identifier.ofVanilla("textures/gui/advancements/backgrounds/adventure.png"),
                AdvancementFrame.TASK,
                true,
                true,
                false
            )
            .criterion("got_runestone", InventoryChangedCriterion.Conditions.items(ValhallaItems.RUNESTONE))
            .rewards(AdvancementRewards.Builder.recipe(RUNESTONE_RECIPE))
            .build(consumer, Valhalla.MOD_ID + ":runestone");
    }

    @Override
    public String getName() {
        return "Valhalla Advancement Provider";
    }
}