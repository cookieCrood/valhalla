package cookie.valhalla.items;

import cookie.valhalla.Valhalla;
import cookie.valhalla.items.consumables.Mead;
import cookie.valhalla.items.resources.Runestone;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ValhallaItems {

    public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Valhalla.MOD_ID, name));
        Item item = itemFactory.apply(settings.registryKey(itemKey));
        Registry.register(Registries.ITEM, itemKey, item);

        return item;
    }

    public static Item register(String name, Item item) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Valhalla.MOD_ID, name));
        Registry.register(Registries.ITEM, itemKey, item);

        return item;
    }

    public static final Item RUNESTONE = register("runestone", Runestone::new, Runestone.SETTINGS);
    public static final Item MEAD = register("mead", Mead::new, Mead.SETTINGS);

    public static void register() {} // load class
}
