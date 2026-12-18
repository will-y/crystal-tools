package dev.willyelton.crystal.tools.datagen;

import dev.willyelton.crystal.tools.Registration;
import dev.willyelton.crystal.tools.client.model.property.Disabled;
import dev.willyelton.crystal.tools.client.model.property.FullCage;
import dev.willyelton.crystal.tools.client.model.property.Lit;
import dev.willyelton.crystal.tools.client.renderer.CrystalShieldRenderer;
import dev.willyelton.crystal.tools.client.renderer.CrystalTridentSpecialRenderer;
import dev.willyelton.crystal.tools.client.renderer.item.properties.BowUseDuration;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.renderer.item.ConditionalItemModel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.special.ShieldSpecialRenderer;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.Optional;
import java.util.stream.Stream;

import static net.minecraft.client.data.models.ItemModelGenerators.TRIM_PREFIX_HELMET;

public class CrystalToolsModels extends ModelProvider {
    public CrystalToolsModels(PackOutput output) {
        super(output);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        // Items
        itemModels.generateFlatItem(Registration.CRYSTAL_UPGRADE_SMITHING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Registration.CRYSTAL_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Registration.CRYSTAL_BACKPACK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Registration.CRYSTAL_COLLAR.get(), ModelTemplates.FLAT_ITEM);
        generateDogCage(itemModels);
        generateCrystalMagnet(itemModels);

        // Tools
        itemModels.generateFlatItem(Registration.CRYSTAL_AIOT.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(Registration.CRYSTAL_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(Registration.CRYSTAL_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(Registration.CRYSTAL_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(Registration.CRYSTAL_ROCKET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Registration.CRYSTAL_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(Registration.CRYSTAL_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generateCrystalBow(itemModels);
        generateCrystalTrident(itemModels);
        itemModels.generateFishingRod(Registration.CRYSTAL_FISHING_ROD.get());
        itemModels.generateSpear(Registration.CRYSTAL_SPEAR.get());
        generateCrystalShield(itemModels);
        generatePortableGenerator(itemModels);

        // Armor
        generateArmors(itemModels, Registration.CRYSTAL_HELMET.get(), Registration.CRYSTAL_CHESTPLATE.get(), Registration.CRYSTAL_LEGGINGS.get(), Registration.CRYSTAL_BOOTS.get());
        itemModels.generateFlatItem(Registration.CRYSTAL_ELYTRA.get(), ModelTemplates.FLAT_ITEM);

        // Blocks
        blockModels.createFurnace(Registration.CRYSTAL_FURNACE.get(), TexturedModel.ORIENTABLE_ONLY_TOP);
        blockModels.createFlatItemModel(Registration.CRYSTAL_FURNACE_ITEM.get());
        blockModels.createFurnace(Registration.CRYSTAL_GENERATOR.get(), TexturedModel.ORIENTABLE_ONLY_TOP);
        blockModels.createFlatItemModel(Registration.CRYSTAL_GENERATOR_ITEM.get());
        blockModels.createFurnace(Registration.CRYSTAL_QUARRY.get(), TexturedModel.ORIENTABLE_ONLY_TOP);
        blockModels.createFlatItemModel(Registration.CRYSTAL_QUARRY_ITEM.get());

        blockModels.createFlatItemModel(Registration.QUARRY_STABILIZER_ITEM.get());
        blockModels.createFlatItemModel(Registration.CRYSTAL_PEDESTAL_ITEM.get());
    }

    private void generateArmors(ItemModelGenerators itemModels, Item helmet, Item chestplate, Item leggings, Item boots) {
        generateArmor(itemModels, helmet);
        generateArmor(itemModels, chestplate);
        generateArmor(itemModels, leggings);
        generateArmor(itemModels, boots);
    }

    private void generateArmor(ItemModelGenerators itemModels, Item item) {
        itemModels.generateDynamicTrimmableItem(item, itemModels.createFlatItemModel(item, ModelTemplates.FLAT_ITEM), TRIM_PREFIX_HELMET, null);
    }

    private void generateCrystalBow(ItemModelGenerators itemModels) {
        Item bowItem = Registration.CRYSTAL_BOW.get();

        ItemModel.Unbaked itemmodel$unbaked = ItemModelUtils.plainModel(itemModels.createFlatItemModel(bowItem, CrystalToolsModelTemplates.CRYSTAL_BOW));
        ItemModel.Unbaked itemmodel$unbaked1 = ItemModelUtils.plainModel(itemModels.createFlatItemModel(bowItem, "_pulling_0", ModelTemplates.BOW));
        ItemModel.Unbaked itemmodel$unbaked2 = ItemModelUtils.plainModel(itemModels.createFlatItemModel(bowItem, "_pulling_1", ModelTemplates.BOW));
        ItemModel.Unbaked itemmodel$unbaked3 = ItemModelUtils.plainModel(itemModels.createFlatItemModel(bowItem, "_pulling_2", ModelTemplates.BOW));
        itemModels.itemModelOutput
                .accept(
                        bowItem,
                        ItemModelUtils.conditional(
                                ItemModelUtils.isUsingItem(),
                                ItemModelUtils.rangeSelect(
                                        new BowUseDuration(),
                                        1F,
                                        itemmodel$unbaked1,
                                        ItemModelUtils.override(itemmodel$unbaked2, 0.65F),
                                        ItemModelUtils.override(itemmodel$unbaked3, 0.9F)
                                ),
                                itemmodel$unbaked
                        )
                );
    }

    private void generateCrystalTrident(ItemModelGenerators itemModels) {
        Item tridentItem = Registration.CRYSTAL_TRIDENT.get();

        ItemModel.Unbaked itemmodel$unbaked = ItemModelUtils.plainModel(itemModels.createFlatItemModel(tridentItem, ModelTemplates.FLAT_ITEM));
        ItemModel.Unbaked itemmodel$unbaked1 = ItemModelUtils.specialModel(
                CrystalToolsModelTemplates.CRYSTAL_TRIDENT_IN_HAND.create(tridentItem, TextureMapping.particle(dev.willyelton.crystal.core.Registration.CRYSTAL_BLOCK.get()), itemModels.modelOutput),
                new CrystalTridentSpecialRenderer.Unbaked()
        );
        ItemModel.Unbaked itemmodel$unbaked2 = ItemModelUtils.specialModel(
                CrystalToolsModelTemplates.CRYSTAL_TRIDENT_THROWING.create(tridentItem, TextureMapping.particle(dev.willyelton.crystal.core.Registration.CRYSTAL_BLOCK.get()), itemModels.modelOutput),
                new CrystalTridentSpecialRenderer.Unbaked()
        );
        ItemModel.Unbaked itemmodel$unbaked3 = ItemModelUtils.conditional(ItemModelUtils.isUsingItem(), itemmodel$unbaked2, itemmodel$unbaked1);
        itemModels.itemModelOutput.accept(tridentItem, ItemModelGenerators.createFlatModelDispatch(itemmodel$unbaked, itemmodel$unbaked3));
    }

    private void generateCrystalShield(ItemModelGenerators itemModels) {
        Item shieldItem = Registration.CRYSTAL_SHIELD.get();
        ItemModel.Unbaked normal = ItemModelUtils.specialModel(CrystalToolsModelTemplates.CRYSTAL_SHIELD.create(shieldItem, TextureMapping.particle(dev.willyelton.crystal.core.Registration.CRYSTAL_BLOCK.get()), itemModels.modelOutput),
                new CrystalShieldRenderer.Unbaked());
        ItemModel.Unbaked blocking = ItemModelUtils.specialModel(
                CrystalToolsModelTemplates.CRYSTAL_SHIELD_BLOCKING.create(shieldItem, TextureMapping.particle(dev.willyelton.crystal.core.Registration.CRYSTAL_BLOCK.get()), itemModels.modelOutput),
                new CrystalShieldRenderer.Unbaked());
        itemModels.itemModelOutput
                .accept(shieldItem, ItemModelUtils.conditional(ShieldSpecialRenderer.DEFAULT_TRANSFORMATION, ItemModelUtils.isUsingItem(), blocking, normal));
    }

    private void generateCrystalMagnet(ItemModelGenerators itemModels) {
        Item magnetItem = Registration.CRYSTAL_MAGNET.get();
        ItemModel.Unbaked enabled = ItemModelUtils.plainModel(itemModels.createFlatItemModel(magnetItem, ModelTemplates.FLAT_ITEM));
        ItemModel.Unbaked disabled = ItemModelUtils.plainModel(itemModels.createFlatItemModel(magnetItem, "_disabled", ModelTemplates.FLAT_ITEM));

        itemModels.itemModelOutput.accept(magnetItem, new ConditionalItemModel.Unbaked(
                Optional.empty(),
                new Disabled(),
                disabled,
                enabled));
    }

    private void generatePortableGenerator(ItemModelGenerators itemModels) {
        Item portableGenerator = Registration.PORTABLE_GENERATOR.get();
        ItemModel.Unbaked unLit = ItemModelUtils.plainModel(itemModels.createFlatItemModel(portableGenerator, ModelTemplates.FLAT_HANDHELD_ITEM));
        ItemModel.Unbaked lit = ItemModelUtils.plainModel(itemModels.createFlatItemModel(portableGenerator, "_lit", ModelTemplates.FLAT_HANDHELD_ITEM));

        itemModels.itemModelOutput.accept(portableGenerator, new ConditionalItemModel.Unbaked(
                Optional.empty(),
                new Lit(),
                lit,
                unLit));
    }

    private void generateDogCage(ItemModelGenerators itemModels) {
        Item portableGenerator = Registration.CRYSTAL_DOG_CAGE.get();
        ItemModel.Unbaked empty = ItemModelUtils.plainModel(itemModels.createFlatItemModel(portableGenerator, ModelTemplates.FLAT_HANDHELD_ITEM));
        ItemModel.Unbaked full = ItemModelUtils.plainModel(itemModels.createFlatItemModel(portableGenerator, "_full", ModelTemplates.FLAT_HANDHELD_ITEM));

        itemModels.itemModelOutput.accept(portableGenerator, new ConditionalItemModel.Unbaked(
                Optional.empty(),
                new FullCage(),
                full,
                empty));
    }

    @Override
    protected Stream<? extends Holder<Block>> getKnownBlocks() {
        return super.getKnownBlocks().filter(h -> !h.value().equals(Registration.QUARRY_STABILIZER.get()) &&
                !h.value().equals(Registration.CRYSTAL_PEDESTAL.get()));
    }
}
