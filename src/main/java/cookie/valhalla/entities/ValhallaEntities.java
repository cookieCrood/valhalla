package cookie.valhalla.entities;

import cookie.valhalla.Valhalla;
import cookie.valhalla.entities.projectile.MjolnirEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ValhallaEntities {

    public static <T extends Entity> EntityType<T> register(String name, EntityType.EntityFactory<T> entityFactory, SpawnGroup spawnGroup, float width, float height) {
        RegistryKey<EntityType<?>> entityKey = RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(Valhalla.MOD_ID, name));
        EntityType<T> entityType = EntityType.Builder.create(entityFactory, spawnGroup).dimensions(width, height).build(entityKey);

        return Registry.register(Registries.ENTITY_TYPE, entityKey, entityType);

    }

    public static final EntityType<MjolnirEntity> MJOLNIR = register("mjolnir", MjolnirEntity::new, SpawnGroup.MISC, 0.5f, 0.5f);

    public static void register() {} // load class

}
