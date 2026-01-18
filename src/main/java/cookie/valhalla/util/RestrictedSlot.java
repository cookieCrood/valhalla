package cookie.valhalla.util;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;

public class RestrictedSlot extends Slot {

    @FunctionalInterface
    public interface InsertCondition {
        boolean execute(ItemStack stack);
    }

    @FunctionalInterface
    public interface ContentChangedAction {
        void execute(ItemStack stack);
    }

    @FunctionalInterface
    public interface  TakeItemAction{
        void execute(ItemStack stack);
    }

    private final InsertCondition condition;
    private final ContentChangedAction action;
    private TakeItemAction takeItemAction   = (ItemStack stack) -> {};

    public static final InsertCondition NOTHING_CONDITION = (ItemStack stack) -> false;

    public static final ContentChangedAction NOTHING_ACTION = (ItemStack stack) -> {};

    public RestrictedSlot(Inventory inventory, int index, int x, int y, InsertCondition condition) {
        this(inventory, index, x, y, condition, NOTHING_ACTION);
    }

    public RestrictedSlot(Inventory inventory, int index, int x, int y, InsertCondition condition, ContentChangedAction action) {
        super(inventory, index, x, y);
        this.condition = condition;
        this.action = action;
    }

    public void setTakeItemAction(TakeItemAction action) {
        this.takeItemAction = action;
    }

    @Override
    public boolean canInsert(ItemStack stack) {
        return this.condition.execute(stack);
    }

    @Override
    public void setStack(ItemStack stack) {
        super.setStack(stack);
        this.action.execute(stack);
    }

    @Override
    public void onTakeItem(PlayerEntity player, ItemStack stack) {
        super.onTakeItem(player, stack);
        this.action.execute(stack);
        this.takeItemAction.execute(stack);
    }

    @Override
    public void onQuickTransfer(ItemStack newItem, ItemStack original) {
        super.onQuickTransfer(newItem, original);
        this.takeItemAction.execute(original);
    }
}
