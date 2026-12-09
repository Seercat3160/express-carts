package expresscarts.items;

import expresscarts.ExpressCarts;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {
    public static final ResourceKey<Item> EXPRESS_MINECART = create("minecart");
    public static final ResourceKey<Item> EXPRESS_CHEST_MINECART = create("chest_minecart");

    private static ResourceKey<Item> create(final String name) {
        return ResourceKey.create(Registries.ITEM, ExpressCarts.id(name));
    }
}
