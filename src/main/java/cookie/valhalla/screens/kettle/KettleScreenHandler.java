package cookie.valhalla.screens.kettle;

import cookie.valhalla.Valhalla;
import cookie.valhalla.items.ValhallaItems;
import cookie.valhalla.screens.ValhallaScreenHandlers;
import cookie.valhalla.util.RestrictedSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;

import java.util.Map;

public class KettleScreenHandler extends ScreenHandler {

    private final Inventory inventory;

    private final int FLASK_SLOT = 0;
    private final int BASE_SLOT = 1;
    private final int SPICE_1_SLOT = 2;
    private final int SPICE_2_SLOT = 3;
    private final int OUTPUT_SLOT = 4;

    private final Map<Item, Item> BASE_TO_OUTPUT_MAP = Map.of(
        Items.HONEYCOMB, ValhallaItems.MEAD
    );

    public KettleScreenHandler(int syncId, PlayerInventory playerInventory) {
        this(syncId, playerInventory, new SimpleInventory(5));
    }

    public KettleScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory) {
        super(ValhallaScreenHandlers.KETTLE, syncId);
        this.inventory = inventory;

        inventory.onOpen(playerInventory.player);

        RestrictedSlot.InsertCondition notFlaskCondition = (ItemStack stack) -> stack.getItem() != ValhallaItems.FLASK;
        RestrictedSlot.InsertCondition isFlaskCondition  = (ItemStack stack) -> stack.getItem() == ValhallaItems.FLASK;

        RestrictedSlot.ContentChangedAction craftAction  = (ItemStack stack) -> {
                updateOutput();
            };

        RestrictedSlot craftedSlot = new RestrictedSlot(inventory, OUTPUT_SLOT, 8 + 4 * 18, 3 * 18, RestrictedSlot.NOTHING_CONDITION);

        craftedSlot.setTakeItemAction((ItemStack stack) -> {
            for (int i = 0; i < 4; i++) {
                ItemStack s = this.slots.get(i).getStack();

                if (!s.isEmpty()) {
                    this.slots.get(i).getStack().decrement(1);
                }
            }

            craftAction.execute(craftedSlot.getStack());
        });

        this.addSlot(new RestrictedSlot(inventory, FLASK_SLOT, 8 + 3 * 18, 18, isFlaskCondition, craftAction));
        this.addSlot(new RestrictedSlot(inventory, BASE_SLOT, 8 + 5 * 18, 18, notFlaskCondition, craftAction));
        this.addSlot(new RestrictedSlot(inventory, SPICE_1_SLOT, 8 + 7 * 18, 2 * 18, notFlaskCondition, craftAction));
        this.addSlot(new RestrictedSlot(inventory, SPICE_2_SLOT, 8 + 7 * 18, 3 * 18, notFlaskCondition, craftAction));
        this.addSlot(craftedSlot);

        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 9; x++) {
                this.addSlot(new Slot(playerInventory, x + y * 9 + 9,
                    8 + x * 18, 85 + y * 18));
            }
        }

        for (int x = 0; x < 9; x++) {
            this.addSlot(new Slot(playerInventory, x, 8 + x * 18, 143));
        }
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return true;
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int index) {
        Slot slot = this.slots.get(index);

        if (!slot.hasStack()) return ItemStack.EMPTY;

        ItemStack original = slot.getStack();
        ItemStack result = original.copy();

        if (index == OUTPUT_SLOT) {
            if (!moveToPlayerInventory(result.copy(), player)) return ItemStack.EMPTY;

            for (int i = 0; i < 4; i++) {
                ItemStack s = this.slots.get(i).getStack();
                if (!s.isEmpty()) s.decrement(1);
            }

            updateOutput();
            return result;
        }

        if (index < inventory.size()) {
            if (!moveToPlayerInventory(original, player)) return ItemStack.EMPTY;
        } else {
            if (!moveToBlockInventory(original)) return ItemStack.EMPTY;
        }

        if (original.isEmpty()) {
            slot.setStack(ItemStack.EMPTY);
        } else {
            slot.markDirty();
        }

        updateOutput();
        return result;
    }


    private boolean moveToPlayerInventory(ItemStack stack, PlayerEntity player) {
        for (int i = inventory.size(); i < slots.size(); i++) {
            Slot playerSlot = slots.get(i);
            if (playerSlot.canInsert(stack)) {
                if (tryMerge(stack, playerSlot)) return true;
            }
        }
        return false;
    }

    private boolean moveToBlockInventory(ItemStack stack) {
        for (int i = 0; i < inventory.size(); i++) {
            Slot blockSlot = slots.get(i);
            if (blockSlot.canInsert(stack)) {
                if (tryMerge(stack, blockSlot)) return true;
            }
        }
        return false;
    }

    private boolean tryMerge(ItemStack source, Slot slot) {
        ItemStack target = slot.getStack();
        if (target.isEmpty()) {
            slot.setStack(source.copy());
            source.setCount(0);
            return true;
        }
        if (ItemStack.areItemsEqual(target, source) && ItemStack.areEqual(target, source)) {
            int transferable = Math.min(source.getCount(), target.getMaxCount() - target.getCount());
            if (transferable > 0) {
                target.increment(transferable);
                source.decrement(transferable);
                return source.isEmpty();
            }
        }
        return false;
    }


    @Override
    public void onClosed(PlayerEntity player) {
        super.onClosed(player);

        if (!player.getWorld().isClient) {
            for (int i = 0; i < inventory.size() - 1; i++) {
                ItemStack stack = inventory.removeStack(i);
                if (!stack.isEmpty()) {
                    player.giveOrDropStack(stack);
                }
            }
            this.slots.get(OUTPUT_SLOT).setStack(ItemStack.EMPTY);
        }
    }

    private ItemStack craft(Inventory inventory) {
        ItemStack baseStack = inventory.getStack(BASE_SLOT);
        ItemStack flaskStack = inventory.getStack(FLASK_SLOT);

        if ( !(baseStack.isEmpty() || flaskStack.isEmpty()) ) {
            Item outputItem = BASE_TO_OUTPUT_MAP.getOrDefault(baseStack.getItem(), null);

            if (outputItem != null) {
                return new ItemStack(outputItem);
            }
        }
        return ItemStack.EMPTY;
    }

    private void updateOutput() {
        this.slots.get(OUTPUT_SLOT).setStack(craft(inventory));
    }
}
