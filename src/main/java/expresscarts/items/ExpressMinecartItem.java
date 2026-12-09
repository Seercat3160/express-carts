package expresscarts.items;

import eu.pb4.polymer.core.api.item.PolymerItem;
import eu.pb4.polymer.core.api.item.PolymerItemUtils;
import eu.pb4.polymer.resourcepack.api.PolymerResourcePackUtils;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MinecartItem;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.Nullable;
//~ if >= 26.1 'xyz.nucleoid.packettweaker' -> 'net.fabricmc.fabric.api.networking.v1.context'
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;

public class ExpressMinecartItem extends MinecartItem implements PolymerItem {
    private final Item polymerItem;

    //~ if >= 26.4 'EntityType<? extends AbstractMinecart> type, Item.Properties properties' -> 'Item.Properties properties'
    public ExpressMinecartItem(Item.Properties properties, Item polymerItem) {
        //~ if >= 26.4 'type, properties' -> 'properties'
        super(properties);
        this.polymerItem = polymerItem;
    }

    @Override
    public Item getPolymerItem(ItemStack itemStack, PacketContext context) {
        return this.polymerItem;
    }


    @Override
    //~ if >= 26.1 'PacketContext context' -> 'PacketContext context, HolderLookup.Provider lookup'
    public ItemStack getPolymerItemStack(ItemStack itemStack, TooltipFlag tooltipType, PacketContext context, HolderLookup.Provider lookup) {
        //~ if >= 26.1 'context' -> 'context, lookup'
        ItemStack out = PolymerItemUtils.createItemStack(itemStack, tooltipType, context, lookup);
        out.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        return out;
    }

    @Override
    //~ if >= 26.1 'PacketContext context' -> 'PacketContext context, HolderLookup.Provider lookup'
    public @Nullable Identifier getPolymerItemModel(ItemStack stack, PacketContext context, HolderLookup.Provider lookup) {
        if (PolymerResourcePackUtils.hasMainPack(context)) {
            return stack.get(DataComponents.ITEM_MODEL);
        } else {
            return this.getPolymerItem(stack, context).getDefaultInstance().get(DataComponents.ITEM_MODEL);
        }
    }

}