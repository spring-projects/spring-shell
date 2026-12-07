/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.springframework.shell.jline.tui.support.search.SearchMatch;
import org.springframework.shell.jline.tui.support.search.SearchMatchResult;

class SearchAlgorithmsSnippets {

	@SuppressWarnings("unused")
	void dump1() {
		// tag::builder[]
		SearchMatch searchMatch = SearchMatch.builder().caseSensitive(false).normalize(false).forward(true).build();
		// end::builder[]
	}

	void dump2() {
		// tag::simple[]
		SearchMatch searchMatch = SearchMatch.builder().caseSensitive(false).normalize(false).forward(true).build();

		SearchMatchResult result = searchMatch.match("foo bar baz", "fbb");

		result.getStart();
		// 0 - start position inclusive
		result.getEnd();
		// 9 - end position exclusive
		result.getPositions();
		// 0,4,8 - positions, inclusive
		result.getScore();
		// 112 - score
		result.getAlgorithm();
		// FuzzyMatchV2SearchMatchAlgorithm - resolved algo
		// end::simple[]
	}

}
