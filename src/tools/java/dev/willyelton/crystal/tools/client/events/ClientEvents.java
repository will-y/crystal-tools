package dev.willyelton.crystal.tools.client.events;


import dev.willyelton.crystal.tools.CrystalTools;
import dev.willyelton.crystal.tools.client.renderer.CrystalToolsRenderTypes;
import dev.willyelton.crystal.tools.client.renderer.QuarryCubeModel;
import net.minecraft.client.renderer.RenderPassLayouts;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;

@EventBusSubscriber(modid = CrystalTools.MODID, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(QuarryCubeModel.LOCATION, QuarryCubeModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerPipeline(RegisterRenderPipelinesEvent event) {
        event.registerStaticPipeline(CrystalToolsRenderTypes.POSITION_COLOR_PIPELINE, RenderPassLayouts.COLOR_ONLY);
    }
}
