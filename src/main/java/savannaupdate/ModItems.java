package savannaupdate;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class ModItems {
    public static final Item BAOBAB_LOG = registerBlockItem("baobab_log", ModBlocks.BAOBAB_LOG);
    public static final Item BAOBAB_WOOD = registerBlockItem("baobab_wood", ModBlocks.BAOBAB_WOOD);
    public static final Item STRIPPED_BAOBAB_LOG = registerBlockItem("stripped_baobab_log", ModBlocks.STRIPPED_BAOBAB_LOG);
    public static final Item STRIPPED_BAOBAB_WOOD = registerBlockItem("stripped_baobab_wood", ModBlocks.STRIPPED_BAOBAB_WOOD);
    public static final Item BAOBAB_PLANKS = registerBlockItem("baobab_planks", ModBlocks.BAOBAB_PLANKS);
    public static final Item BAOBAB_LEAVES = registerBlockItem("baobab_leaves", ModBlocks.BAOBAB_LEAVES);
    public static final Item BAOBAB_SAPLING = registerBlockItem("baobab_sapling", ModBlocks.BAOBAB_SAPLING);

    public static final Item OSTRICH_SPAWN_EGG = register("ostrich_spawn_egg",
            new SpawnEggItem(new Item.Properties().setId(key("ostrich_spawn_egg")).spawnEgg(ModEntities.OSTRICH)));

    public static final Item ANTELOPE_SPAWN_EGG = register("antelope_spawn_egg",
            new SpawnEggItem(new Item.Properties().setId(key("antelope_spawn_egg")).spawnEgg(ModEntities.ANTELOPE)));

    public static final Item ANTELOPE_HORN = register("antelope_horn",
            new Item(new Item.Properties().setId(key("antelope_horn"))));

    private static ResourceKey<Item> key(String path) {
        return ResourceKey.create(Registries.ITEM, SavannaUpdate.id(path));
    }

    private static Item registerBlockItem(String path, net.minecraft.world.level.block.Block block) {
        return register(path, new BlockItem(block, new Item.Properties().setId(key(path))));
    }

    private static Item register(String path, Item item) {
        return net.minecraft.core.Registry.register(BuiltInRegistries.ITEM, SavannaUpdate.id(path), item);
    }

    public static void register() {
        // Static initialization handles registration
    }
}
