package expresscarts.entities;

import expresscarts.ExpressCarts;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;

public class ModEntityTypeIds {
    public static final ResourceKey<EntityType<?>> EXPRESS_MINECART = create("minecart");
    public static final ResourceKey<EntityType<?>> EXPRESS_CHEST_MINECART = create("chest_minecart");

    private static ResourceKey<EntityType<?>> create(final String name) {
        return ResourceKey.create(Registries.ENTITY_TYPE, ExpressCarts.id(name));
    }
}
