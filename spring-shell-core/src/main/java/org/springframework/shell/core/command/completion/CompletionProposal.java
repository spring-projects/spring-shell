/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command.completion;

import org.jspecify.annotations.Nullable;

import java.util.Objects;

/**
 * Represents a proposal for TAB completion, made not only of the text to append, but also
 * metadata about the proposal.
 *
 * @author Eric Bottard
 * @author Piotr Olaszewski
 */
public class CompletionProposal {

	/**
	 * The actual value of the proposal.
	 */
	private String value;

	/**
	 * The text displayed while the proposal is being considered.
	 */
	private String displayText;

	/**
	 * The description for the proposal.
	 */
	private @Nullable String description;

	/**
	 * The category of the proposal, which may be used to group proposals together.
	 */
	private @Nullable String category;

	/**
	 * Whether the proposal should bypass escaping and quoting rules. This is useful for
	 * command proposals, which can appear as true multi-word Strings.
	 */
	private boolean dontQuote = false;

	/**
	 * Whether the proposal cant be completed further. By setting complete to false then
	 * it will not append an space making it easier to continue tab completion
	 */
	private boolean complete = true;

	public CompletionProposal(String value) {
		this.value = this.displayText = value;
	}

	public String value() {
		return value;
	}

	public CompletionProposal value(String value) {
		this.value = value;
		return this;
	}

	public String displayText() {
		return displayText;
	}

	public CompletionProposal displayText(String displayText) {
		this.displayText = displayText;
		return this;
	}

	public @Nullable String description() {
		return description;
	}

	public CompletionProposal description(@Nullable String description) {
		this.description = description;
		return this;
	}

	public @Nullable String category() {
		return category;
	}

	public CompletionProposal category(String category) {
		this.category = category;
		return this;
	}

	public CompletionProposal complete(boolean complete) {
		this.complete = complete;
		return this;
	}

	public boolean complete() {
		return complete;
	}

	public CompletionProposal dontQuote(boolean dontQuote) {
		this.dontQuote = dontQuote;
		return this;
	}

	public boolean dontQuote() {
		return dontQuote;
	}

	@Override
	public String toString() {
		return value;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		CompletionProposal that = (CompletionProposal) o;
		return dontQuote == that.dontQuote && Objects.equals(value, that.value)
				&& Objects.equals(displayText, that.displayText) && Objects.equals(description, that.description)
				&& Objects.equals(category, that.category);
	}

	@Override
	public int hashCode() {
		return Objects.hash(value, displayText, description, category, dontQuote);
	}

}
