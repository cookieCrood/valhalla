package cookie.valhalla.entities;

import cookie.valhalla.Valhalla;
import cookie.valhalla.blocks.ValhallaBlocks;
import cookie.valhalla.entities.blockEntities.KettleEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ValhallaBlockEntities {

    public static final BlockEntityType<KettleEntity> KETTLE =
        Registry.register(
            Registries.BLOCK_ENTITY_TYPE,
            Identifier.of(Valhalla.MOD_ID, "kettle"),
            FabricBlockEntityTypeBuilder.create(
                KettleEntity::new,
                ValhallaBlocks.KETTLE
            ).build(null)
        );

    public static void register() {}
}

