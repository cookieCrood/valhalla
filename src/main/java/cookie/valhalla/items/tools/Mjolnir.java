package cookie.valhalla.items.tools;

import cookie.valhalla.entities.projectile.MjolnirEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.WeaponComponent;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class Mjolnir extends Item {
    public static final Item.Settings SETTINGS = new  Item.Settings()
        .component(
            DataComponentTypes.ATTRIBUTE_MODIFIERS,
            AttributeModifiersComponent.builder()
                .add(
                    EntityAttributes.ATTACK_DAMAGE,
                    new EntityAttributeModifier(
                        Identifier.of("valhalla", "mjolnir_damage"), 8.0,
                        EntityAttributeModifier.Operation.ADD_VALUE
                    ),
                    AttributeModifierSlot.MAINHAND
                )
                .add(
                    EntityAttributes.ATTACK_SPEED,
                    new EntityAttributeModifier(
                        Identifier.of("valhalla", "mjolnir_speed"), -3f,
                        EntityAttributeModifier.Operation.ADD_VALUE
                    ),
                    AttributeModifierSlot.MAINHAND
                )
                .build()
        )
        .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
        .fireproof();

    private static final float THROWING_VELOCITY = 1f;

    public Mjolnir(Item.Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (world.isClient) {
            return ActionResult.PASS;
        }

        world.playSound(null, user.getBlockPos(), SoundEvents.ITEM_AXE_SCRAPE, net.minecraft.sound.SoundCategory.PLAYERS, 1f, 1f);


        Vec3d look = user.getRotationVec(1.0F);

        MjolnirEntity mjolnir = new MjolnirEntity(world, user);
        mjolnir.setPosition(
            user.getX(),
            user.getEyeY() - 0.1,
            user.getZ()
        );

        mjolnir.setVelocity(
            look.x * THROWING_VELOCITY,
            look.y * THROWING_VELOCITY,
            look.z * THROWING_VELOCITY
        );

        mjolnir.setYaw(user.getYaw());
        mjolnir.setPitch(user.getPitch());

        world.spawnEntity(mjolnir);

        user.getStackInHand(hand).decrement(1);

        return ActionResult.SUCCESS;
    }

}
