/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command.completion;

import org.jspecify.annotations.Nullable;
import org.springframework.shell.core.command.CommandOption;

import java.util.Collections;
import java.util.List;

/**
 * A default implementation of the {@link CompletionProvider} interface that provides
 * completion proposals for enum-type command options and handles prefix generation for
 * command options based on the current input context.
 *
 * @author David Pilar
 * @since 4.0.1
 */
public class DefaultCompletionProvider implements CompletionProvider {

	@Override
	public List<CompletionProposal> apply(CompletionContext context) {
		if (context.getCommandOption() == null || !context.getCommandOption().type().isEnum()) {
			return Collections.emptyList();
		}
		return new EnumCompletionProvider(context.getCommandOption().type(),
				getPrefix(context.currentWord(), context.getCommandOption()))
			.apply(context);
	}

	private String getPrefix(@Nullable String currentWord, CommandOption option) {
		String prefix = "";
		if (currentWord == null) {
			return prefix;
		}

		if (option.longName() != null && currentWord.startsWith("--" + option.longName() + "=")) {
			prefix = "--" + option.longName();
		}
		else if (option.shortName() != ' ' && currentWord.startsWith("-" + option.shortName() + "=")) {
			prefix = "-" + option.shortName();
		}
		return prefix;
	}

}
