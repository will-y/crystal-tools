package dev.willyelton.crystal.tools.datagen;

import dev.willyelton.crystal.core.common.tag.CrystalCoreTags;
import dev.willyelton.crystal.tools.Registration;
import dev.willyelton.crystal.tools.common.crafting.CrystalAIOTRecipe;
import dev.willyelton.crystal.tools.common.crafting.CrystalElytraRecipe;
import dev.willyelton.crystal.tools.common.crafting.CrystalGeneratorRecipe;
import dev.willyelton.crystal.tools.common.crafting.CrystalQuarryRecipe;
import dev.willyelton.crystal.tools.common.crafting.CrystalShieldTotemRecipe;
import dev.willyelton.crystal.tools.common.crafting.CrystalSmithingRecipe;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SpecialRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Optional;

import static dev.willyelton.crystal.core.datagen.CrystalCoreRecipes.HAS_CRYSTAL;

public class CrystalToolsRecipes extends RecipeProvider {

    public CrystalToolsRecipes(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes() {
        // Basic
        shaped(RecipeCategory.MISC, Registration.CRYSTAL_UPGRADE_SMITHING_TEMPLATE.get())
                .pattern("iii")
                .pattern("ici")
                .pattern("ini")
                .define('i', dev.willyelton.crystal.core.Registration.NETHERITE_INFUSED_CRYSTAL_SHARD.get())
                .define('n', Items.NETHERITE_INGOT)
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shapeless(RecipeCategory.MISC, Registration.CRYSTAL_UPGRADE_SMITHING_TEMPLATE.get(), 2)
                .requires(dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .requires(Registration.CRYSTAL_UPGRADE_SMITHING_TEMPLATE.get())
                .requires(Items.NETHERITE_INGOT)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output, Registration.CRYSTAL_UPGRADE_SMITHING_TEMPLATE.getId() + "_dupe");

        shaped(RecipeCategory.MISC, Registration.CRYSTAL_COLLAR.get(), 1)
                .pattern("s s")
                .pattern("nsn")
                .pattern(" c ")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('n', CrystalCoreTags.RODS_METAL_NETHERITE)
                .define('s', Items.STRING)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shapeless(RecipeCategory.TOOLS, Registration.CRYSTAL_DOG_CAGE.get(), 1)
                .requires(Items.IRON_BARS)
                .requires(dev.willyelton.crystal.core.Registration.CRYSTAL_BLOCK_ITEM.get())
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        // Tools
        shaped(RecipeCategory.TOOLS, Registration.CRYSTAL_AXE.get())
                .pattern("cc")
                .pattern("cs")
                .pattern(" s")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('s', CrystalCoreTags.RODS_METAL_NETHERITE)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.TOOLS, Registration.CRYSTAL_HOE.get())
                .pattern("cc")
                .pattern(" s")
                .pattern(" s")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('s', CrystalCoreTags.RODS_METAL_NETHERITE)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.TOOLS, Registration.CRYSTAL_PICKAXE.get())
                .pattern("ccc")
                .pattern(" s ")
                .pattern(" s ")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('s', CrystalCoreTags.RODS_METAL_NETHERITE)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.TOOLS, Registration.CRYSTAL_SHOVEL.get())
                .pattern("c")
                .pattern("s")
                .pattern("s")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('s', CrystalCoreTags.RODS_METAL_NETHERITE)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.COMBAT, Registration.CRYSTAL_SWORD.get())
                .pattern("c")
                .pattern("c")
                .pattern("s")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('s', CrystalCoreTags.RODS_METAL_NETHERITE)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.COMBAT, Registration.CRYSTAL_SPEAR.get())
                .pattern("  c")
                .pattern(" s ")
                .pattern("s  ")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('s', CrystalCoreTags.RODS_METAL_NETHERITE)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.COMBAT, Registration.CRYSTAL_BOW.get())
                .pattern(" sc")
                .pattern("s c")
                .pattern(" sc")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('s', CrystalCoreTags.RODS_METAL_NETHERITE)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.FOOD, Registration.CRYSTAL_APPLE.get())
                .pattern("ccc")
                .pattern("cac")
                .pattern("ccc")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('a', Items.ENCHANTED_GOLDEN_APPLE)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.TOOLS, Registration.CRYSTAL_ROCKET.get())
                .pattern("ccc")
                .pattern("crc")
                .pattern("ccc")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('r', Items.FIREWORK_ROCKET)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.TOOLS, Registration.CRYSTAL_TRIDENT.get())
                .pattern("ccc")
                .pattern("sts")
                .pattern(" s ")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('t', Items.TRIDENT)
                .define('s', CrystalCoreTags.RODS_METAL_NETHERITE)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.TOOLS, Registration.CRYSTAL_FISHING_ROD.get())
                .pattern("  s")
                .pattern(" st")
                .pattern("s c")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('t', Items.STRING)
                .define('s', CrystalCoreTags.RODS_METAL_NETHERITE)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.MISC, Registration.CRYSTAL_SHIELD.get())
                .pattern(" c ")
                .pattern("tsc")
                .pattern(" c ")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('t', CrystalCoreTags.RODS_METAL_NETHERITE)
                .define('s', Items.SHIELD)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.TOOLS, Registration.CRYSTAL_BACKPACK.get())
                .pattern("lcl")
                .pattern("chc")
                .pattern("lcl")
                .define('l', Items.LEATHER)
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('h', Items.CHEST)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.TOOLS, Registration.CRYSTAL_MAGNET.get())
                .pattern(" cr")
                .pattern("cic")
                .pattern("rc ")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('i', Items.IRON_INGOT)
                .define('r', Items.REDSTONE)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.TOOLS, Registration.PORTABLE_GENERATOR.get())
                .pattern(" p ")
                .pattern("pgp")
                .pattern(" s ")
                .define('p', Items.PISTON)
                .define('g', Registration.CRYSTAL_GENERATOR.get())
                .define('s', CrystalCoreTags.RODS_METAL_NETHERITE)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        // Machines
        shaped(RecipeCategory.MISC, Registration.CRYSTAL_FURNACE.get())
                .pattern("ccc")
                .pattern("cfc")
                .pattern("ccc")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('f', Items.FURNACE)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.MISC, Registration.QUARRY_STABILIZER.get(), 4)
                .pattern("c")
                .pattern("n")
                .define('c', dev.willyelton.crystal.core.Registration.CRYSTAL.get())
                .define('n', Items.NETHERITE_INGOT)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        shaped(RecipeCategory.MISC, Registration.CRYSTAL_PEDESTAL.get())
                .pattern("n")
                .pattern("b")
                .pattern("c")
                .define('n', Items.NETHERITE_INGOT)
                .define('b', dev.willyelton.crystal.core.Registration.CRYSTAL_BLOCK.get())
                .define('c', Items.CHEST)
                .unlockedBy("has_crystal", HAS_CRYSTAL)
                .save(output);

        // Special
        SpecialRecipeBuilder
                .special(CrystalAIOTRecipe::new)
                .save(output, Registration.CRYSTAL_AIOT.getId().toString());

        SpecialRecipeBuilder
                .special(CrystalElytraRecipe::new)
                .save(output, Registration.CRYSTAL_ELYTRA.getId().toString());

        SpecialRecipeBuilder
                .special(CrystalGeneratorRecipe::new)
                .save(output, Registration.CRYSTAL_GENERATOR_ITEM.getId().toString());

        SpecialRecipeBuilder
                .special(CrystalQuarryRecipe::new)
                .save(output, Registration.CRYSTAL_QUARRY_ITEM.getId().toString());

        SpecialRecipeBuilder
                .special(CrystalShieldTotemRecipe::new)
                .save(output, Registration.CRYSTAL_SHIELD.getId() + "_totem");

        crystalSmithing(Items.NETHERITE_HELMET, Registration.CRYSTAL_HELMET, output);
        crystalSmithing(Items.NETHERITE_CHESTPLATE, Registration.CRYSTAL_CHESTPLATE, output);
        crystalSmithing(Items.NETHERITE_LEGGINGS, Registration.CRYSTAL_LEGGINGS, output);
        crystalSmithing(Items.NETHERITE_BOOTS, Registration.CRYSTAL_BOOTS, output);
    }

    protected void crystalSmithing(Item ingredientItem, DeferredHolder<Item, ? extends Item> resultItem, RecipeOutput output) {
        ResourceKey<Recipe<?>> resourceKey = ResourceKey.create(Registries.RECIPE, Identifier.parse(resultItem.getId() + "_smithing"));

        Advancement.Builder advancement$builder = output.advancement()
                .rewards(AdvancementRewards.Builder.recipe(resourceKey))
                .addCriterion("has_crystal", HAS_CRYSTAL);

        CrystalSmithingRecipe smithingtransformrecipe = new CrystalSmithingRecipe(Optional.of(Ingredient.of(Registration.CRYSTAL_UPGRADE_SMITHING_TEMPLATE.get())),
                Ingredient.of(ingredientItem), Optional.of(Ingredient.of(dev.willyelton.crystal.core.Registration.CRYSTAL.get())),
                new ItemStackTemplate(resultItem.get()));

        output.accept(resourceKey, smithingtransformrecipe,
                advancement$builder.build(resourceKey.identifier().withPrefix("recipes/" + RecipeCategory.TOOLS.getFolderName() + "/")));
    }
}
