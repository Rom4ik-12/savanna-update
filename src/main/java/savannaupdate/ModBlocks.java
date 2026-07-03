package savannaupdate;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TintedParticleLeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class ModBlocks {
    public static final Block BAOBAB_LOG = register("baobab_log", new RotatedPillarBlock(
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_LOG)
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .setId(key("baobab_log"))
    ));

    public static final Block BAOBAB_WOOD = register("baobab_wood", new RotatedPillarBlock(
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_WOOD)
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .setId(key("baobab_wood"))
    ));

    public static final Block STRIPPED_BAOBAB_LOG = register("stripped_baobab_log", new RotatedPillarBlock(
            BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_ACACIA_LOG)
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .setId(key("stripped_baobab_log"))
    ));

    public static final Block STRIPPED_BAOBAB_WOOD = register("stripped_baobab_wood", new RotatedPillarBlock(
            BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_ACACIA_WOOD)
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .setId(key("stripped_baobab_wood"))
    ));

    public static final Block BAOBAB_PLANKS = register("baobab_planks", new Block(
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS)
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .setId(key("baobab_planks"))
    ));

    public static final Block BAOBAB_LEAVES = register("baobab_leaves", new TintedParticleLeavesBlock(
            0.01f,
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_LEAVES)
                    .setId(key("baobab_leaves"))
    ));

    public static final Block BAOBAB_SAPLING = register("baobab_sapling", new SaplingBlock(
            ModTreeGrowers.BAOBAB,
            BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_SAPLING)
                    .setId(key("baobab_sapling"))
    ));

    private static ResourceKey<Block> key(String path) {
        return ResourceKey.create(Registries.BLOCK, SavannaUpdate.id(path));
    }

    private static Block register(String path, Block block) {
        return net.minecraft.core.Registry.register(BuiltInRegistries.BLOCK, SavannaUpdate.id(path), block);
    }

    public static void register() {
        // Static initialization handles registration
    }
}
