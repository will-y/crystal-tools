package dev.willyelton.crystal.tools.common.inventory;

import dev.willyelton.crystal.core.utils.TransferUtils;
import dev.willyelton.crystal.tools.Registration;
import dev.willyelton.crystal.tools.common.components.DataComponents;
import it.unimi.dsi.fastutil.ints.Int2IntArrayMap;
import it.unimi.dsi.fastutil.ints.Int2IntMap;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemUtil;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CrystalBackpackInventory extends ListComponentItemHandler {

    // TODO: Do I even need this constructor?
    public CrystalBackpackInventory(int size) {
        super(ItemAccess.forStack(new ItemStack(Registration.CRYSTAL_BACKPACK)), dev.willyelton.crystal.core.common.datacomponent.DataComponents.ITEM_INVENTORY.get(), size);
    }

    public CrystalBackpackInventory(ItemStack stack, ItemAccess access) {
        super(access, dev.willyelton.crystal.core.common.datacomponent.DataComponents.ITEM_INVENTORY.get(), (stack.getOrDefault(DataComponents.CAPACITY, 0) + 1) * 9);
    }

    @Override
    public boolean isValid(int slot, ItemResource resource) {
        return resource.toStack().canFitInsideContainerItems();
    }

    public ItemStack insertStack(ItemStack stack) {
        return ItemUtil.insertItemReturnRemaining(this, stack, false, null);
    }

    public void sort(SortType sortType) {
        List<ItemStack> stacks = getAllStacks();
        stacks.sort(getComparator(sortType, stacks));

        TransferUtils.clear(this);

        stacks.forEach(this::insertStack);
    }

    public int getLastStack() {
        for (int i = size() - 1; i >= 0; i--) {
            if (!this.getResource(i).isEmpty()) {
                return i;
            }
        }

        return -1;
    }

    private Comparator<ItemStack> getComparator(SortType type, List<ItemStack> stacks) {
        return switch (type) {
            case QUANTITY -> quantityComparator(stacks).thenComparing(idComparator());
            case NAME -> nameComparator().thenComparing(idComparator());
            case MOD -> modComparator().thenComparing(idComparator());
            case ID -> idComparator();
        };
    }

    private List<ItemStack> getAllStacks() {
        List<ItemStack> stacks = new ArrayList<>();

        for (int i = 0; i < size(); i++) {
            ItemResource resource = getResource(i);
            if (!resource.isEmpty()) {
                stacks.add(resource.toStack(getAmountAsInt(i)));
            }
        }

        return stacks;
    }

    private Comparator<ItemStack> quantityComparator(List<ItemStack> stacks) {
        Int2IntMap map = new Int2IntArrayMap();

        for (ItemStack stack : stacks) {
            map.merge(getItemId(stack), stack.getCount(), Integer::sum);
        }

        return Comparator.comparingInt((ItemStack stack) -> this.getItemQuantity(stack, map)).reversed();
    }

    private Comparator<ItemStack> nameComparator() {
        return Comparator.comparing(this::getItemName);
    }

    private Comparator<ItemStack> modComparator() {
        return Comparator.comparing(this::getItemMod);
    }

    private Comparator<ItemStack> idComparator() {
        return Comparator.comparing(this::getItemId);
    }

    private int getItemQuantity(ItemStack stack, Int2IntMap quantities) {
        return quantities.get(getItemId(stack));
    }

    private String getItemName(ItemStack stack) {
        return stack.getDisplayName().getString();
    }

    private String getItemMod(ItemStack stack) {
        return stack.getItem().getCreatorModId(stack);
    }

    private int getItemId(ItemStack stack) {
        return Item.getId(stack.getItem());
    }

    public enum SortType {
        QUANTITY, NAME, MOD, ID
    }
}
