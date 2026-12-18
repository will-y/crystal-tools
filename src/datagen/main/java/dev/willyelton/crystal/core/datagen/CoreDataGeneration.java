package dev.willyelton.crystal.core.datagen;

import dev.willyelton.crystal.core.utils.constants.ApiConstants;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = ApiConstants.CORE_MOD_ID)
public class CoreDataGeneration {

    @SubscribeEvent
    public static void generate(GatherDataEvent.Client event) {
        event.addProvider(CrystalCoreModels::new);
        event.addProvider(CrystalCoreBlockTags::new);
        event.addProvider(CrystalCoreItemTags::new);
        event.addProvider(CrystalCoreDataMapGenerator::new);
    }

    @SubscribeEvent
    public static void generateRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.gatherFor(ApiConstants.CORE_MOD_ID)
                .recipe(CrystalCoreRecipes::new)
                .lootTable(new LootTableProvider.SubProviderEntry(CrystalCoreLootTables::new, LootContextParamSets.BLOCK));
    }
}
