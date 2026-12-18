package dev.willyelton.crystal.tools.common.crafting;

import dev.willyelton.crystal.tools.Registration;
import dev.willyelton.crystal.core.common.datacomponent.DataComponents;
import dev.willyelton.crystal.core.common.datacomponent.LevelableBlockEntityData;
import dev.willyelton.crystal.tools.common.config.CrystalToolsConfig;
import dev.willyelton.crystal.core.utils.ToolUtils;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.ShapedCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.stream.Stream;

public class CrystalGeneratorRecipe extends CrystalToolsRecipe {
    public static final CrystalGeneratorRecipe INSTANCE = new CrystalGeneratorRecipe();

    @Override
    public boolean matches(CraftingInput input, Level level) {
        if (input.width() != 3 || input.height() != 3) return false;

        return input.getItem(0, 0).is(Items.REDSTONE_BLOCK) &&
                input.getItem(0, 1).is(dev.willyelton.crystal.core.Registration.CRYSTAL.get()) &&
                input.getItem(0, 2).is(Items.REDSTONE_BLOCK) &&
                input.getItem(1, 0).is(dev.willyelton.crystal.core.Registration.CRYSTAL.get()) &&
                input.getItem(1, 1).is(Registration.CRYSTAL_FURNACE_ITEM.get()) &&
                input.getItem(1, 2).is(dev.willyelton.crystal.core.Registration.CRYSTAL.get()) &&
                input.getItem(2, 0).is(Items.REDSTONE_BLOCK) &&
                input.getItem(2, 1).is(dev.willyelton.crystal.core.Registration.CRYSTAL.get()) &&
                input.getItem(2, 2).is(Items.REDSTONE_BLOCK);
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        ItemStack result = new ItemStack(Registration.CRYSTAL_GENERATOR_ITEM.get());

        ItemStack furnaceItem = input.getItem(1, 1);

        LevelableBlockEntityData furnaceData = furnaceItem.get(DataComponents.LEVELABLE_BLOCK_ENTITY_DATA);
        if (furnaceData != null) {
            int points = furnaceData.points().getTotalPoints() + furnaceData.skillPoints();
            int cap = ToolUtils.getNewCap(CrystalToolsConfig.GENERATOR_BASE_EXPERIENCE_CAP.get(), points);
            LevelableBlockEntityData generatorData = new LevelableBlockEntityData(points, cap);
            result.set(DataComponents.LEVELABLE_BLOCK_ENTITY_DATA, generatorData);
        }

        return result;
    }

    @Override
    public RecipeSerializer<? extends CustomRecipe> getSerializer() {
        return Registration.CRYSTAL_GENERATOR_RECIPE.get();
    }

    @Override
    public List<ItemStack> getInputs() {
        return Stream.of(Items.REDSTONE_BLOCK, dev.willyelton.crystal.core.Registration.CRYSTAL.get(), Items.REDSTONE_BLOCK,
                dev.willyelton.crystal.core.Registration.CRYSTAL.get(), Registration.CRYSTAL_FURNACE_ITEM.get(), dev.willyelton.crystal.core.Registration.CRYSTAL.get(),
                Items.REDSTONE_BLOCK, dev.willyelton.crystal.core.Registration.CRYSTAL.get(), Items.REDSTONE_BLOCK).map(ItemStack::new).toList();
    }

    @Override
    public ItemStackTemplate getOutput() {
        return new ItemStackTemplate(Registration.CRYSTAL_GENERATOR_ITEM.get());
    }

    @Override
    public List<RecipeDisplay> display() {
        return List.of(new ShapedCraftingRecipeDisplay(3, 3,
                getIngredients().stream().map(Ingredient::display).toList(), new SlotDisplay.ItemStackSlotDisplay(getOutput()),
                new SlotDisplay.ItemSlotDisplay(Items.CRAFTING_TABLE)));
    }
}
