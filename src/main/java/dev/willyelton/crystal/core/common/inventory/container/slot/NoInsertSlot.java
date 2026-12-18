package dev.willyelton.crystal.core.common.inventory.container.slot;

import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.IndexModifier;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;

public class NoInsertSlot extends CrystalSlotItemHandler {
    public NoInsertSlot(ResourceHandler<ItemResource> handler, IndexModifier<ItemResource> indexModifier, int index,
                        int xPosition, int yPosition, Slot.Section section) {
        super(handler, indexModifier, index, xPosition, yPosition, section);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return false;
    }
}
