package dev.willyelton.crystal.tools.datagen;

import dev.willyelton.crystal.core.common.event.DatapackRegistryEvents;
import dev.willyelton.crystal.tools.CrystalTools;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = CrystalTools.MODID)
public class DataGeneration {

    @SubscribeEvent
    public static void generate(GatherDataEvent.Client event) {
        event.addProvider(CrystalToolsModels::new);
        event.addProvider(CrystalToolsBlockTags::new);
        event.addProvider(CrystalToolsItemTags::new);
        event.addProvider(CrystalToolsEntityTypeTags::new);
        event.addProvider(CrystalToolsDataMaps::new);
    }

    @SubscribeEvent
    public static void generateRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.gatherFor(CrystalTools.MODID)
                .lootTable(new LootTableProvider.SubProviderEntry(CrystalToolsLootTables::new, LootContextParamSets.BLOCK))
                .recipe(CrystalToolsRecipes::new);

        event.gatherFor(CrystalTools.MODID, "minecraft")
                .add(DatapackRegistryEvents.SKILL_DATA_REGISTRY_KEY_ITEMS, CrystalToolsItemSkillTrees::register)
                .add(DatapackRegistryEvents.SKILL_DATA_REGISTRY_KEY_BLOCKS, CrystalToolsBlockSkillTrees::register)
                .add(DatapackRegistryEvents.SKILL_DATA_REGISTRY_KEY_ENTITIES, CrystalToolsEntitySkillTrees::register);
    }
}
