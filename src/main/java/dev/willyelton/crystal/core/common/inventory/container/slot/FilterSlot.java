package dev.willyelton.crystal.core.common.inventory.container.slot;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.IndexModifier;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;

public class FilterSlot extends SubScreenSlot {
    public FilterSlot(ResourceHandler<ItemResource> handler, IndexModifier<ItemResource> indexModifier,
                      int index, int xPosition, int yPosition, Slot.Section section) {
        super(handler, indexModifier, index, xPosition, yPosition, section);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return false;
    }

    @Override
    public boolean mayPickup(Player playerIn) {
        return false;
    }

    @Override
    public void onClicked(ItemStack stack) {
        ItemStack toInsert;
        if (stack.isEmpty()) {
            toInsert = ItemStack.EMPTY;
        } else {
            toInsert = stack.copy();
            toInsert.setCount(1);
        }

        set(toInsert);
        setChanged();
    }
}
