package dev.willyelton.crystal.tools.client;

import com.mojang.serialization.MapCodec;
import dev.willyelton.crystal.tools.CrystalTools;
import dev.willyelton.crystal.tools.Registration;
import dev.willyelton.crystal.tools.client.gui.CrystalBackpackScreen;
import dev.willyelton.crystal.tools.client.gui.CrystalFurnaceScreen;
import dev.willyelton.crystal.tools.client.gui.CrystalGeneratorScreen;
import dev.willyelton.crystal.tools.client.gui.CrystalPedestalScreen;
import dev.willyelton.crystal.tools.client.gui.CrystalQuarryScreen;
import dev.willyelton.crystal.tools.client.gui.FilterConfigScreen;
import dev.willyelton.crystal.tools.client.gui.PortableGeneratorScreen;
import dev.willyelton.crystal.tools.client.model.property.Disabled;
import dev.willyelton.crystal.tools.client.model.property.FullCage;
import dev.willyelton.crystal.tools.client.model.property.Lit;
import dev.willyelton.crystal.tools.client.particle.quarry.breakblock.QuarryBreakParticleProvider;
import dev.willyelton.crystal.tools.client.renderer.CrystalShieldRenderer;
import dev.willyelton.crystal.tools.client.renderer.CrystalTridentRenderer;
import dev.willyelton.crystal.tools.client.renderer.CrystalTridentSpecialRenderer;
import dev.willyelton.crystal.tools.client.renderer.blockentity.CrystalPedestalBlockEntityRenderer;
import dev.willyelton.crystal.tools.client.renderer.blockentity.CrystalQuarryBlockEntityRenderer;
import dev.willyelton.crystal.tools.client.renderer.item.properties.BowUseDuration;
import dev.willyelton.crystal.tools.common.inventory.container.AbstractGeneratorContainerMenu;
import dev.willyelton.crystal.tools.common.inventory.container.CrystalBackpackContainerMenu;
import dev.willyelton.crystal.tools.common.inventory.container.CrystalFurnaceContainerMenu;
import dev.willyelton.crystal.tools.common.inventory.container.CrystalMagnetContainerMenu;
import dev.willyelton.crystal.tools.common.inventory.container.CrystalPedestalContainerMenu;
import dev.willyelton.crystal.tools.common.inventory.container.CrystalQuarryContainerMenu;
import dev.willyelton.crystal.tools.common.levelable.block.entity.CrystalPedestalBlockEntity;
import dev.willyelton.crystal.tools.common.levelable.block.entity.CrystalQuarryBlockEntity;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static dev.willyelton.crystal.tools.Registration.QUARRY_BREAK_PARTICLE;

public class ClientRegistration {

    public static final DeferredRegister<MapCodec<? extends RangeSelectItemModelProperty>> RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPES = DeferredRegister.create(ClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE, CrystalTools.MODID);
    public static final DeferredRegister<ParticleProvider<?>> PARTICLE_PROVIDERS = DeferredRegister.create(ClientRegistries.PARTICLE_PROVIDER, CrystalTools.MODID);
    public static final DeferredRegister<EntityRendererProvider<?>> ENTITY_RENDERER_PROVIDERS = DeferredRegister.create(ClientRegistries.ENTITY_RENDERER, CrystalTools.MODID);
    public static final DeferredRegister<BlockEntityRendererProvider<?, ?>> BLOCK_ENTITY_RENDERER_PROVIDERS = DeferredRegister.create(ClientRegistries.BLOCK_ENTITY_RENDERER, CrystalTools.MODID);
    public static final DeferredRegister<MapCodec<? extends ConditionalItemModelProperty>> CONDITIONAL_ITEM_MODEL_PROPERTY_TYPES = DeferredRegister.create(ClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, CrystalTools.MODID);
    public static final DeferredRegister<MenuScreens.ScreenConstructor<?, ?>> MENU_SCREENS = DeferredRegister.create(ClientRegistries.MENU_SCREEN, CrystalTools.MODID);
    public static final DeferredRegister<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> SPECIAL_RENDERERS = DeferredRegister.create(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, CrystalTools.MODID);

    public static final DeferredHolder<MapCodec<? extends RangeSelectItemModelProperty>, MapCodec<? extends RangeSelectItemModelProperty>> BOW_USE_DURATION = RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPES.register("bow_use_duration", () -> BowUseDuration.MAP_CODEC);

    public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<?>> QUARRY_PARTICLE_PROVIDER = PARTICLE_PROVIDERS.register(QUARRY_BREAK_PARTICLE.getId().getPath(), QuarryBreakParticleProvider::new);

    public static final DeferredHolder<?, ?> TRIDENT_ENTITY_RENDERER_PROVIDER = ENTITY_RENDERER_PROVIDERS.register(Registration.CRYSTAL_TRIDENT_ENTITY.getId().getPath(), () -> (EntityRendererProvider<ThrownTrident>) CrystalTridentRenderer::new);

    public static final DeferredHolder<?, ?> QUARRY_BLOCK_ENTITY_RENDERER_PROVIDER = BLOCK_ENTITY_RENDERER_PROVIDERS.register(Registration.CRYSTAL_QUARRY_BLOCK_ENTITY.getId().getPath(), () -> (BlockEntityRendererProvider<CrystalQuarryBlockEntity, CrystalQuarryBlockEntityRenderer.QuarryRenderState>) CrystalQuarryBlockEntityRenderer::new);
    public static final DeferredHolder<?, ?> PEDESTAL_BLOCK_ENTITY_RENDERER_PROVIDER = BLOCK_ENTITY_RENDERER_PROVIDERS.register(Registration.CRYSTAL_PEDESTAL_BLOCK_ENTITY.getId().getPath(), () -> (BlockEntityRendererProvider<CrystalPedestalBlockEntity, CrystalPedestalBlockEntityRenderer.PedestalRenderState>) CrystalPedestalBlockEntityRenderer::new);

    public static final DeferredHolder<MapCodec<? extends ConditionalItemModelProperty>, MapCodec<Disabled>> DISABLED_CONDITIONAL_ITEM_PROPERTY = CONDITIONAL_ITEM_MODEL_PROPERTY_TYPES.register("disabled", () -> Disabled.MAP_CODEC);
    public static final DeferredHolder<MapCodec<? extends ConditionalItemModelProperty>, MapCodec<Lit>> LIT_CONDITIONAL_ITEM_PROPERTY = CONDITIONAL_ITEM_MODEL_PROPERTY_TYPES.register("lit", () -> Lit.MAP_CODEC);
    public static final DeferredHolder<MapCodec<? extends ConditionalItemModelProperty>, MapCodec<FullCage>> FULL_CAGE_CONDITIONAL_ITEM_PROPERTY = CONDITIONAL_ITEM_MODEL_PROPERTY_TYPES.register("full_cage", () -> FullCage.MAP_CODEC);

    public static final DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<CrystalFurnaceContainerMenu, CrystalFurnaceScreen>> FURNACE_MENU_SCREEN = MENU_SCREENS.register(Registration.CRYSTAL_FURNACE_CONTAINER.getId().getPath(), () -> CrystalFurnaceScreen::new);
    public static final DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<AbstractGeneratorContainerMenu, CrystalGeneratorScreen>> GENERATOR_MENU_SCREEN = MENU_SCREENS.register(Registration.CRYSTAL_GENERATOR_CONTAINER.getId().getPath(), () -> CrystalGeneratorScreen::new);
    public static final DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<AbstractGeneratorContainerMenu, PortableGeneratorScreen>> PORTABLE_GENERATOR_MENU_SCREEN = MENU_SCREENS.register(Registration.PORTABLE_CRYSTAL_GENERATOR_CONTAINER.getId().getPath(), () -> PortableGeneratorScreen::new);
    public static final DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<CrystalQuarryContainerMenu, CrystalQuarryScreen>> QUARRY_MENU_SCREEN = MENU_SCREENS.register(Registration.CRYSTAL_QUARRY_CONTAINER.getId().getPath(), () -> CrystalQuarryScreen::new);
    public static final DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<CrystalBackpackContainerMenu, CrystalBackpackScreen>> BACKPACK_MENU_SCREEN = MENU_SCREENS.register(Registration.CRYSTAL_BACKPACK_CONTAINER.getId().getPath(), () -> CrystalBackpackScreen::new);
    public static final DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<CrystalPedestalContainerMenu, CrystalPedestalScreen>> PEDESTAL_MENU_SCREEN = MENU_SCREENS.register(Registration.CRYSTAL_PEDESTAL_CONTAINER.getId().getPath(), () -> CrystalPedestalScreen::new);
    public static final DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<CrystalMagnetContainerMenu, FilterConfigScreen<CrystalMagnetContainerMenu, CrystalBackpackScreen>>> MAGNET_MENU_SCREEN = MENU_SCREENS.register(Registration.CRYSTAL_MAGNET_CONTAINER.getId().getPath(), () -> (menu, inventory, title) -> new FilterConfigScreen<>(menu, inventory, null, false));

    public static final DeferredHolder<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>, MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> TRIDENT_SPECIAL_RENDERER = SPECIAL_RENDERERS.register("crystal_trident", () -> CrystalTridentSpecialRenderer.Unbaked.MAP_CODEC);
    public static final DeferredHolder<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>, MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> SHIELD_SPECIAL_RENDERER = SPECIAL_RENDERERS.register("crystal_shield", () -> CrystalShieldRenderer.Unbaked.MAP_CODEC);

    public static void init(IEventBus modEventBus) {
        RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPES.register(modEventBus);
        PARTICLE_PROVIDERS.register(modEventBus);
        ENTITY_RENDERER_PROVIDERS.register(modEventBus);
        BLOCK_ENTITY_RENDERER_PROVIDERS.register(modEventBus);
        CONDITIONAL_ITEM_MODEL_PROPERTY_TYPES.register(modEventBus);
        MENU_SCREENS.register(modEventBus);
        SPECIAL_RENDERERS.register(modEventBus);
    }
}
