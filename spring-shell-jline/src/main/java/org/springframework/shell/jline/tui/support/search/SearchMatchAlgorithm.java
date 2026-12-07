/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.support.search;

/**
 * Interface to match given text with a pattern into a result.
 *
 * @author Janne Valkealahti
 */
@FunctionalInterface
public interface SearchMatchAlgorithm {

	/**
	 * Match given text with pattern as a result.
	 * @param caseSensitive the caseSensitive
	 * @param normalize the normalize
	 * @param forward the forward
	 * @param text the test
	 * @param pattern the pattern
	 * @return a search match result
	 */
	SearchMatchResult match(boolean caseSensitive, boolean normalize, boolean forward, String text, String pattern);

}
