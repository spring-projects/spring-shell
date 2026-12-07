/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import org.jspecify.annotations.Nullable;

/**
 * A Formatter is responsible for the initial rendering of a value to lines of text.
 *
 * <p>
 * Note that this representation is likely to be altered later in the pipeline, for the
 * purpose of text wrapping and aligning. The role of a formatter is merely to give the
 * raw text representation (<i>e.g.</i> format numbers).
 * </p>
 *
 * @author Eric Bottard
 * @author Piotr Olaszewski
 */
public interface Formatter {

	public String[] format(@Nullable Object value);

}
