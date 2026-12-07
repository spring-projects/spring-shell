/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command.completion;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.util.StringUtils;

import static java.nio.file.FileVisitOption.FOLLOW_LINKS;

/**
 * A {@link CompletionProvider} that can populate names of local {@link File}s, either
 * absolute or relative to the current working directory.
 *
 * @author Eric Bottard
 * @author Janne Valkealahti
 * @author Piotr Olaszewski
 * @author Mahmoud Ben Hassine
 */
public class FileNameCompletionProvider implements CompletionProvider {

	@Override
	public List<CompletionProposal> apply(CompletionContext completionContext) {
		String input = completionContext.currentWordUpToCursor();

		Path dir = Paths.get("");
		String prefix;
		if (StringUtils.hasText(input)) {
			int lastSlash = input.lastIndexOf(File.separatorChar);
			if (lastSlash > -1) {
				dir = Paths.get(input.substring(0, lastSlash + 1));
			}
			prefix = input.substring(lastSlash + 1);
		}
		else {
			prefix = "";
		}

		try {
			return Files
				.find(dir, 1, (p, a) -> p.getFileName() != null && p.getFileName().toString().startsWith(prefix),
						FOLLOW_LINKS)
				.map(p -> {
					boolean directory = Files.isDirectory(p);
					String value = p.toString() + (directory ? File.separatorChar : "");
					return new CompletionProposal(value).complete(!directory);
				})
				.collect(Collectors.toList());
		}
		catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}

}
