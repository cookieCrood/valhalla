package cookie.valhalla.items;

import cookie.valhalla.Valhalla;
import cookie.valhalla.blocks.ValhallaBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ValhallaItemGroup {

    public static ItemGroup VALHALLA_GROUP;

    public static void register() {
        VALHALLA_GROUP = Registry.register(
                Registries.ITEM_GROUP,
                Identifier.of(Valhalla.MOD_ID, "valhalla"),
                FabricItemGroup.builder()
                        .icon(() -> new ItemStack(ValhallaItems.RUNESTONE))
                        .displayName(Text.translatable("itemGroup.valhalla"))
                        .entries((context, entries) -> {
                            entries.add(ValhallaItems.RUNESTONE);
                            entries.add(ValhallaItems.MEAD);
                            entries.add(ValhallaItems.FLASK);

                            entries.add(ValhallaItems.MJOLNIR);

                            entries.add(ValhallaBlocks.KETTLE.asItem());
                        })
                        .build()
        );
    }
}
