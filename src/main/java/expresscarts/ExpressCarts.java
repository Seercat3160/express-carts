package expresscarts;

import dev.xpple.betterconfig.api.ModConfigBuilder;
import dev.xpple.betterconfig.util.WrappedArgumentType;
import eu.pb4.polymer.core.api.entity.PolymerEntityUtils;
import eu.pb4.polymer.resourcepack.api.PolymerResourcePackUtils;
import expresscarts.config.BlockArgumentType;
import expresscarts.config.BlockTypeAdapter;
import expresscarts.entities.ModEntityTypes;
import expresscarts.items.ModItems;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.metadata.ModMetadata;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.ResourceArgument;
import net.minecraft.core.Holder;
//? if <= 26.3
//import net.minecraft.core.dispenser.MinecartDispenseItemBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.*;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
//? if <= 26.3
//import net.minecraft.world.level.block.DispenserBlock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;

public class ExpressCarts implements ModInitializer {
    public static final String MOD_ID = "expresscarts";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        FabricLoader instance = FabricLoader.getInstance();
        ModMetadata metadata = instance.getModContainer(ExpressCarts.MOD_ID).orElseThrow().getMetadata();

        new ModConfigBuilder<CommandSourceStack, CommandBuildContext>(ExpressCarts.MOD_ID, ExpressCartsConfig.class)
                .registerTypeHierarchy(Block.class, new BlockTypeAdapter(), context -> {
                    // The converted (wrapped) argument type only works on servers (not singleplayer), the native
                    // argument type only works in singleplayer.
                    // This does not break LAN connections to a singleplayer world because the /cconfig command is not
                    // available to the remote players in this case.
                    if (instance.getEnvironmentType() == EnvType.CLIENT) {
                        return new BlockArgumentType();
                    } else {
                        //~ if >= 26.4 'context, Registries.BLOCK' -> 'Registries.BLOCK'
                        return new WrappedArgumentType.Converted<>(ResourceArgument.resource(Registries.BLOCK)) {
                            @Override
                            //~ if >= 26.4 '<Block>' -> '<?>'
                            public Block convert(Holder.Reference<?> nativeType) {
                                return (Block) nativeType.value();
                            }
                        };
                    }
                })
                .build();

        PolymerEntityUtils.registerType(ModEntityTypes.EXPRESS_MINECART_ENTITY);
        PolymerEntityUtils.registerType(ModEntityTypes.EXPRESS_CHEST_MINECART_ENTITY);
        PolymerResourcePackUtils.addModAssets(ExpressCarts.MOD_ID);

        ModItems.initialize();

        //? if <= 26.3 {
        /*DispenserBlock.registerBehavior(ModItems.EXPRESS_MINECART, new MinecartDispenseItemBehavior(ModEntityTypes.EXPRESS_MINECART_ENTITY));
        DispenserBlock.registerBehavior(ModItems.EXPRESS_CHEST_MINECART, new MinecartDispenseItemBehavior(ModEntityTypes.EXPRESS_CHEST_MINECART_ENTITY));
        *///?}

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(Commands.literal("expresscarts").executes(context -> {
                context.getSource().sendSuccess(() -> buildConfigurationMessage(metadata), false);
                return 1;
            }))
        );

        LOGGER.info("Express Carts ready!");
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    // TODO: improve this
    Component buildConfigurationMessage(ModMetadata metadata) {
        return Component.empty()
                .append(Component.translatable(
                        "expresscarts.command.expresscarts",
                        Component.literal(metadata.getName())
                                .withStyle(Style.EMPTY
                                        .withUnderlined(true)
                                        .withColor(ChatFormatting.BLUE)
                                        .withHoverEvent(new HoverEvent.ShowText(Component.translatable("expresscarts.command.expresscarts.hover.github")))
                                        .withClickEvent(new ClickEvent.OpenUrl(URI.create(metadata.getContact().get("sources").orElse("https://example.com"))))
                                ),
                        metadata.getVersion().getFriendlyString())
                )
                .append("\nCurrent Configuration:\n")
                .append(Component.translatable("expresscarts.command.expresscarts.config.maxMinecartSpeed", ExpressCartsConfig.maxMinecartSpeed))
                .append("\n")
                .append(Component.translatable("expresscarts.command.expresscarts.config.waterSpeedMultiplier", ExpressCartsConfig.waterSpeedMultiplier))
                .append("\n")
                .append(Component.translatable("expresscarts.command.expresscarts.config.brakingEnabled", String.valueOf(ExpressCartsConfig.brakingEnabled)))
                .append("\n")
                .append(Component.translatable("expresscarts.command.expresscarts.config.brakeSlowdown", ExpressCartsConfig.brakeSlowdown))
                .append("\n")
                .append(Component.translatable("expresscarts.command.expresscarts.config.fastUnpoweredSlowdown", String.valueOf(ExpressCartsConfig.fastUnpoweredSlowdown)))
                .append("\n")
                .append(Component.translatable("expresscarts.command.expresscarts.config.fallDamageMultiplier", ExpressCartsConfig.fallDamageMultiplier))
                .append("\n")
                .append(Component.translatable("expresscarts.command.expresscarts.config.loadChunks", String.valueOf(ExpressCartsConfig.loadChunks)))
                .append("\n")
                .append(buildBlockOverridesMessage());
    }

    Component buildBlockOverridesMessage() {
        var overrides = ExpressCartsConfig.blockSpeedMultipliers;

        if (overrides.isEmpty()) {
            return Component.translatable("expresscarts.command.expresscarts.config.blockSpeedMultipliers.none");
        }

        MutableComponent messageComponent;
        if (overrides.size() == 1) {
            messageComponent = Component.translatable("expresscarts.command.expresscarts.config.blockSpeedMultipliers.one");
        } else {
            messageComponent = Component.translatable("expresscarts.command.expresscarts.config.blockSpeedMultipliers.some", overrides.size()).copy();
        }

        for (var entry : overrides.entrySet()) {
            messageComponent.append("\n");
            messageComponent.append(Component.translatable("expresscarts.command.expresscarts.config.blockSpeedMultipliers.entry", BuiltInRegistries.BLOCK.getKey(entry.getKey()).toString(), entry.getValue()));
        }

        return messageComponent;
    }

}
