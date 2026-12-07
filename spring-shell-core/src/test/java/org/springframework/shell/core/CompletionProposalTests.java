/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.shell.core.command.completion.CompletionProposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CompletionProposalTests {

	private final String PROPOSAL = "test proposal";

	private final String DESCRIPTION = "description";

	private final String DISPLAY_TEXT = "displayText";

	private final boolean DONT_QUOTE = true;

	private final String CATEGORY = "category";

	CompletionProposal completionProposal;

	@BeforeEach
	public void setup() {
		completionProposal = new CompletionProposal(PROPOSAL);
		completionProposal.category(CATEGORY);
		completionProposal.description(DESCRIPTION);
		completionProposal.displayText(DISPLAY_TEXT);
		completionProposal.dontQuote(DONT_QUOTE);
	}

	@Test
	public void equals() {
		CompletionProposal completionProposal2 = new CompletionProposal(PROPOSAL);
		completionProposal2.category(CATEGORY);
		completionProposal2.description(DESCRIPTION);
		completionProposal2.displayText(DISPLAY_TEXT);
		completionProposal2.dontQuote(DONT_QUOTE);

		assertEquals(completionProposal, completionProposal2);
	}

	@Test
	public void hashcode() {
		CompletionProposal completionProposal2 = new CompletionProposal(PROPOSAL);
		completionProposal2.category(CATEGORY);
		completionProposal2.description(DESCRIPTION);
		completionProposal2.displayText(DISPLAY_TEXT);
		completionProposal2.dontQuote(DONT_QUOTE);
		assertEquals(completionProposal.hashCode(), completionProposal2.hashCode());
	}

}