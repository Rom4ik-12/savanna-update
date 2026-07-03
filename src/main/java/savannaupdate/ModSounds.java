package savannaupdate;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent OSTRICH_AMBIENT = register("entity.ostrich.ambient");
    public static final SoundEvent OSTRICH_HURT = register("entity.ostrich.hurt");
    public static final SoundEvent ANTELOPE_AMBIENT = register("entity.antelope.ambient");
    public static final SoundEvent ANTELOPE_HURT = register("entity.antelope.hurt");

    private static SoundEvent register(String path) {
        ResourceKey<SoundEvent> key = ResourceKey.create(Registries.SOUND_EVENT, SavannaUpdate.id(path));
        SoundEvent sound = SoundEvent.createVariableRangeEvent(SavannaUpdate.id(path));
        return net.minecraft.core.Registry.register(BuiltInRegistries.SOUND_EVENT, SavannaUpdate.id(path), sound);
    }

    public static void register() {
        // Static initialization handles registration
    }
}
