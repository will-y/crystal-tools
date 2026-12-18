package dev.willyelton.crystal.core.datagen;

import dev.willyelton.crystal.core.Registration;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class CrystalCoreBlockTags extends BlockTagsProvider {

    public CrystalCoreBlockTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                Registration.CRYSTAL_BLOCK.key(),
                Registration.CRYSTAL_ORE.key(),
                Registration.CRYSTAL_DEEPSLATE_ORE.key(),
                Registration.NETHERITE_INFUSED_CRYSTAL_GEODE.key());
    }
}
