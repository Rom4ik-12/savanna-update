package savannaupdate;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import savannaupdate.entity.AntelopeEntity;
import savannaupdate.entity.OstrichEntity;

public class ModEntities {
    public static final EntityType<OstrichEntity> OSTRICH = register("ostrich",
            EntityType.Builder.of(OstrichEntity::new, MobCategory.CREATURE)
                    .sized(1.0f, 2.0f)
                    .clientTrackingRange(10));

    public static final EntityType<AntelopeEntity> ANTELOPE = register("antelope",
            EntityType.Builder.of(AntelopeEntity::new, MobCategory.CREATURE)
                    .sized(1.2f, 1.6f)
                    .clientTrackingRange(10));

    public static final EntityType<savannaupdate.entity.NomadEntity> NOMAD = register("nomad",
            EntityType.Builder.of(savannaupdate.entity.NomadEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 1.95f)
                    .clientTrackingRange(10));

    private static <T extends net.minecraft.world.entity.Entity> EntityType<T> register(String path, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, SavannaUpdate.id(path));
        return net.minecraft.core.Registry.register(BuiltInRegistries.ENTITY_TYPE, SavannaUpdate.id(path), builder.build(key));
    }

    public static void register() {
        // Static initialization handles registration
    }
}
