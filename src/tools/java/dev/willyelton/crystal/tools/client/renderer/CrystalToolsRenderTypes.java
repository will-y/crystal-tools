package dev.willyelton.crystal.tools.client.renderer;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import dev.willyelton.crystal.tools.CrystalTools;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.EntityRenderPipelineVariant;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

import static dev.willyelton.crystal.tools.CrystalTools.rl;
import static net.minecraft.client.renderer.pipeline.RenderPipelines.GLOBALS_SNIPPET;
import static net.minecraft.client.renderer.rendertype.RenderType.create;

public class CrystalToolsRenderTypes {
    public static final Identifier QUARRY_LASER_LOCATION = Identifier.fromNamespaceAndPath(CrystalTools.MODID, "textures/entity/quarry_laser.png");

    // TODO: Removing the depth makes this weird, but i kinda like it more
    public static final RenderPipeline.Snippet POSITION_COLOR_SNIPPET = RenderPipeline.builder(GLOBALS_SNIPPET)
            .withBindGroupLayout(BindGroupLayouts.PROJECTION)
            .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
            .withVertexShader("core/position_color")
            .withFragmentShader("core/position_color")
            .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
            .withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            .withCull(false)
            .buildSnippet();

    public static RenderPipeline POSITION_COLOR_PIPELINE = RenderPipeline.builder(POSITION_COLOR_SNIPPET)
            .withLocation(rl("pipeline/block_overlay"))
            .withCull(false)
            .build();

//    public static final VertexFormat POSITION_TEX_LIGHTMAP_COLOR = VertexFormat.builder()
//            .add("Position", VertexFormatElement.POSITION)
//            .add("UV0", VertexFormatElement.UV0)
//            .add("UV2", VertexFormatElement.UV2)
//            .add("Color", VertexFormatElement.COLOR)
//            .build();

    // Copied from the DEBUG_QUADS Render Type (not entirely now because of depth)
    private static final RenderSetup BLOCK_OVERLAY_SETUP = RenderSetup.builder(
            stage -> POSITION_COLOR_PIPELINE
            )
            .sortOnUpload()
            .createRenderSetup();

    public static final RenderType BLOCK_OVERLAY = create(
            "CrystalToolsBlockOverlay",
            BLOCK_OVERLAY_SETUP);

    private static final RenderSetup QUARRY_LASER_SETUP = RenderSetup.builder(
            stage -> RenderPipelines.beaconBeam(new RenderPipelines.BeaconBeamParameters(true, stage))
            )
            .sortOnUpload()
            .withTexture("Sampler0", QUARRY_LASER_LOCATION)
            .createRenderSetup();
    public static final RenderType QUARRY_LASER = create("QuarryLaser",
            QUARRY_LASER_SETUP);

    private static final RenderSetup QUARRY_CUBE_SETUP = RenderSetup.builder(
            stage -> RenderPipelines.entity(new RenderPipelines.EntityParameters(EntityRenderPipelineVariant.CUTOUT, stage))
            )
            .sortOnUpload()
            .withTexture("Sampler0", rl("textures/entity/crystal_quarry_cube.png"))
            .useOverlay()
            .createRenderSetup();
    public static final RenderType QUARRY_CUBE = create("QuarryCube",
            QUARRY_CUBE_SETUP);
}
