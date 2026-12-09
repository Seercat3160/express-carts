package expresscarts.items;

import expresscarts.entities.ModEntityTypes;
import net.minecraft.core.Registry;
//? if >= 26.4
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.function.Function;

public class ModItems {
    public static final Item EXPRESS_MINECART = registerMinecart(ModItemIds.EXPRESS_MINECART, ModEntityTypes.EXPRESS_MINECART_ENTITY, Items.MINECART);
    public static final Item EXPRESS_CHEST_MINECART = registerMinecart(ModItemIds.EXPRESS_CHEST_MINECART, ModEntityTypes.EXPRESS_CHEST_MINECART_ENTITY, Items.CHEST_MINECART);

    public static Item register(final ResourceKey<Item> id, final Function<Item.Properties, Item> itemFactory, final Item.Properties properties) {
        Item item = itemFactory.apply(properties.setId(id));

        return Registry.register(BuiltInRegistries.ITEM, id, item);
    }

    private static Item registerMinecart(
            final ResourceKey<Item> id, final EntityType<? extends AbstractMinecart> type, final Item polymerItem
    ) {
        return register(
                id,
                //~ if >= 26.4 '(type, p' -> '(p'
                p -> new ExpressMinecartItem(p, polymerItem),
                new Item.Properties().stacksTo(1)
                        //? if >= 26.4
                        .spawns(type).dispensed(DispenseBehaviorIds.MINECART)
        );
    }

    public static void initialize() {
    }
}
