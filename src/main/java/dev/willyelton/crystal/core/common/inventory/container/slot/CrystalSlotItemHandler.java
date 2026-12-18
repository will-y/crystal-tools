package dev.willyelton.crystal.core.common.inventory.container.slot;

import net.minecraft.world.inventory.Slot;
import net.neoforged.neoforge.transfer.IndexModifier;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;

public class CrystalSlotItemHandler extends ResourceHandlerSlot {
    private boolean active = true;
    private final int index;

    public CrystalSlotItemHandler(ItemStacksResourceHandler itemHandler, int index, int xPosition, int yPosition, Slot.Section section) {
        this(itemHandler, itemHandler::set, index, xPosition, yPosition, section);
    }

    public CrystalSlotItemHandler(ResourceHandler<ItemResource> itemHandler, IndexModifier<ItemResource> slotModifier,
                                  int index, int xPosition, int yPosition, Slot.Section section) {
        super(itemHandler, slotModifier, index, xPosition, yPosition, section);
        this.index = index;
    }

    @Override
    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getIndex() {
        return index;
    }
}