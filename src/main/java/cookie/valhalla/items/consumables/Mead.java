package cookie.valhalla.items.consumables;

import net.minecraft.component.type.ConsumableComponents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.minecraft.item.consume.UseAction;
import net.minecraft.world.World;

public class Mead extends Item {
    public static final Item.Settings SETTINGS = new Item.Settings()
        .food(
            new FoodComponent.Builder()
                .nutrition(4)
                .alwaysEdible()
                .build(),

            ConsumableComponents.food()
                .consumeEffect(new ApplyEffectsConsumeEffect(new StatusEffectInstance(StatusEffects.SPEED, 120 * 20, 1), 1.0f))
                .consumeEffect(new ApplyEffectsConsumeEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 120 * 20, 1), 0.1f))
                .build()
        );

    public Mead(Item.Settings settings) {
        super(
            settings
        );
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        PlayerEntity u = (PlayerEntity) user;
        ItemStack result = super.finishUsing(stack, world, user);

        if (!world.isClient) {
            ItemStack bottle = new ItemStack(net.minecraft.item.Items.GLASS_BOTTLE);

            if (!u.getInventory().insertStack(bottle)) {
                u.dropItem(bottle, false);
            }
        }

        return result;
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.DRINK;
    }
}
