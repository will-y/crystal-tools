package dev.willyelton.crystal.tools.common.crafting;

import dev.willyelton.crystal.core.common.datacomponent.DataComponents;
import dev.willyelton.crystal.tools.Registration;
import dev.willyelton.crystal.core.common.datacomponent.LevelableBlockEntityData;
import dev.willyelton.crystal.core.utils.ToolUtils;
import dev.willyelton.crystal.tools.common.config.CrystalToolsConfig;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;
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

public class CrystalQuarryRecipe extends CrystalToolsRecipe {
    public static final CrystalQuarryRecipe INSTANCE = new CrystalQuarryRecipe();

    @Override
    public boolean matches(CraftingInput input, Level level) {
        if (input.width() != 3 || input.height() != 3) return false;

        List<ItemStack> inputs = getInputs();
        for (int i = 0; i < inputs.size(); i++) {
            if (!input.getItem(i % 3, i / 3).is(inputs.get(i).getItem())) {
                return false;
            }
        }

        return true;
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        ItemStack result = new ItemStack(Registration.CRYSTAL_QUARRY_ITEM);

        ItemStack aiotItem = input.getItem(1, 1);

        int points = (int) (getPoints(aiotItem) * CrystalToolsConfig.QUARRY_INITIAL_POINT_MULTIPLIER.get());
        int cap = ToolUtils.getNewCap(CrystalToolsConfig.QUARRY_BASE_EXPERIENCE_CAP.get(), points);

        LevelableBlockEntityData skillData = new LevelableBlockEntityData(points, cap);
        result.set(DataComponents.LEVELABLE_BLOCK_ENTITY_DATA, skillData);

        return result;
    }

    @Override
    public RecipeSerializer<? extends CustomRecipe> getSerializer() {
        return Registration.CRYSTAL_QUARRY_RECIPE.get();
    }

    @Override
    public List<ItemStack> getInputs() {
        return Stream.of(dev.willyelton.crystal.core.Registration.CRYSTAL_BLOCK_ITEM.get(), dev.willyelton.crystal.core.Registration.CRYSTAL.get(), dev.willyelton.crystal.core.Registration.CRYSTAL_BLOCK_ITEM.get(),
                dev.willyelton.crystal.core.Registration.CRYSTAL.get(), Registration.CRYSTAL_AIOT.get(), dev.willyelton.crystal.core.Registration.CRYSTAL.get(), Items.NETHERITE_INGOT,
                Items.NETHERITE_INGOT, Items.NETHERITE_INGOT).map(ItemStack::new).toList();
    }

    @Override
    public ItemStackTemplate getOutput() {
        ItemStackTemplate output = new ItemStackTemplate(Registration.CRYSTAL_QUARRY_ITEM.get());
        DataComponentPatch patch = DataComponentPatch.builder()
                .set(net.minecraft.core.component.DataComponents.LORE,
                        new ItemLore(List.of(Component.literal(
                                String.format("Will take %d%% of the points from the AIOT used to craft this.", (int) (CrystalToolsConfig.QUARRY_INITIAL_POINT_MULTIPLIER.get() * 100))))))
                .build();
        output.apply(patch);
        return output;
    }

    @Override
    public List<RecipeDisplay> display() {
        return List.of(new ShapedCraftingRecipeDisplay(3, 3,
                getIngredients().stream().map(Ingredient::display).toList(), new SlotDisplay.ItemStackSlotDisplay(getOutput()),
                new SlotDisplay.ItemSlotDisplay(Items.CRAFTING_TABLE)));
    }
}
