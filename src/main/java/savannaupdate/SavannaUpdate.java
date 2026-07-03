package savannaupdate;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import savannaupdate.entity.AntelopeEntity;
import savannaupdate.entity.OstrichEntity;

public class SavannaUpdate implements ModInitializer {
    public static final String MOD_ID = "savanna_update";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    public static ResourceKey<?> key(net.minecraft.core.Registry<?> registry, String path) {
        return ResourceKey.create(registry.key(), id(path));
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Savanna Update");

        ModBlocks.register();
        ModItems.register();
        ModEntities.register();
        ModFeatures.register();
        ModSounds.register();
        ModEvents.register();

        registerCreativeTabs();

        FabricDefaultAttributeRegistry.register(ModEntities.OSTRICH, OstrichEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.ANTELOPE, AntelopeEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.NOMAD, savannaupdate.entity.NomadEntity.createAttributes());

        BiomeModifications.addFeature(
                BiomeSelectors.tag(net.minecraft.tags.BiomeTags.IS_SAVANNA),
                GenerationStep.Decoration.VEGETAL_DECORATION,
                ResourceKey.create(Registries.PLACED_FEATURE, id("baobab"))
        );

        BiomeModifications.addSpawn(
                BiomeSelectors.tag(net.minecraft.tags.BiomeTags.IS_SAVANNA),
                MobCategory.CREATURE,
                ModEntities.OSTRICH,
                8, 2, 4
        );

        BiomeModifications.addSpawn(
                BiomeSelectors.tag(net.minecraft.tags.BiomeTags.IS_SAVANNA),
                MobCategory.CREATURE,
                ModEntities.ANTELOPE,
                12, 4, 6
        );
    }

    private static void registerCreativeTabs() {
        ResourceKey<CreativeModeTab> buildingBlocks = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath("minecraft", "building_blocks"));
        ResourceKey<CreativeModeTab> naturalBlocks = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath("minecraft", "natural_blocks"));
        ResourceKey<CreativeModeTab> spawnEggs = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath("minecraft", "spawn_eggs"));

        CreativeModeTabEvents.modifyOutputEvent(buildingBlocks).register(output -> {
            output.accept(ModItems.BAOBAB_LOG);
            output.accept(ModItems.BAOBAB_WOOD);
            output.accept(ModItems.STRIPPED_BAOBAB_LOG);
            output.accept(ModItems.STRIPPED_BAOBAB_WOOD);
            output.accept(ModItems.BAOBAB_PLANKS);
        });

        CreativeModeTabEvents.modifyOutputEvent(naturalBlocks).register(output -> {
            output.accept(ModItems.BAOBAB_LEAVES);
            output.accept(ModItems.BAOBAB_SAPLING);
        });

        CreativeModeTabEvents.modifyOutputEvent(spawnEggs).register(output -> {
            output.accept(ModItems.OSTRICH_SPAWN_EGG);
            output.accept(ModItems.ANTELOPE_SPAWN_EGG);
        });
    }
}
