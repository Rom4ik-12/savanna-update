package savannaupdate;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class ModTreeGrowers {
    public static final TreeGrower BAOBAB = new TreeGrower(
            "savanna_update:baobab",
            Optional.empty(),
            Optional.of(ResourceKey.create(net.minecraft.core.registries.Registries.CONFIGURED_FEATURE, SavannaUpdate.id("baobab"))),
            Optional.empty()
    );
}
