package expresscarts.config;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
//~ if >= 26.4 'SharedSuggestionProvider' -> 'suggestions.SuggestionContext'
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

public class BlockArgumentType implements ArgumentType<Block> {
    @Override
    public Block parse(StringReader reader) throws CommandSyntaxException {
        var initialCursor = reader.getCursor();
        var res = Identifier.read(reader);
        var block = BuiltInRegistries.BLOCK.getOptional(res);
        if (block.isEmpty()) {
            reader.setCursor(initialCursor);
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownArgument().createWithContext(reader);
        }
        return block.get();
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
        //~ if >= 26.4 'SharedSuggestionProvider' -> 'SuggestionContext'
        return SuggestionContext.suggestResource(BuiltInRegistries.BLOCK.keySet(), builder);
    }
}
