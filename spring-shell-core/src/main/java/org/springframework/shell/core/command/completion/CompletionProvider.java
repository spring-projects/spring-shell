/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command.completion;

import java.util.List;
import java.util.function.Function;

/**
 * Interface resolving completion proposals.
 *
 * @author Janne Valkealahti
 */
@FunctionalInterface
public interface CompletionProvider extends Function<CompletionContext, List<CompletionProposal>> {

}
