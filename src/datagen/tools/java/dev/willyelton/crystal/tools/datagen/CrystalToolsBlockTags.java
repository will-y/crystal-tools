package dev.willyelton.crystal.tools.datagen;

import dev.willyelton.crystal.tools.Registration;
import dev.willyelton.crystal.tools.common.tags.CrystalToolsTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class CrystalToolsBlockTags extends BlockTagsProvider {
    public CrystalToolsBlockTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                Registration.CRYSTAL_FURNACE.key(),
                Registration.CRYSTAL_GENERATOR.key(),
                Registration.CRYSTAL_QUARRY.key(),
                Registration.QUARRY_STABILIZER.key(),
                Registration.CRYSTAL_PEDESTAL.key());

        tag(CrystalToolsTags.MINABLE_WITH_AIOT)
                .addTag(BlockTags.MINEABLE_WITH_AXE)
                .addTag(BlockTags.MINEABLE_WITH_HOE)
                .addTag(BlockTags.MINEABLE_WITH_PICKAXE)
                .addTag(BlockTags.MINEABLE_WITH_SHOVEL)
                .addTag(BlockTags.SWORD_EFFICIENT);
    }
}
