package net.searchies.searchlib.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModLangProvider extends FabricLanguageProvider {
    public ModLangProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add("key.category.searchlib.category", "Search Lib");
        translationBuilder.add("key.searchlib.disable_particles", "Disable Particles");
        translationBuilder.add("key.searchlib.muted_message_warning", "Show Message warnings");
        translationBuilder.add("key.searchlib.muted_global_warning", "Show Global Chat warnings");
    }
}
