/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.screen;

import java.util.List;

import org.jline.utils.AttributedString;
import org.jline.utils.Display;

/**
 * Interface for an implementation which is able to return list of
 * {@link AttributedString} usually used together with {@link Display}.
 *
 * @author Janne Valkealahti
 */
public interface DisplayLines {

	/**
	 * Gets a list of screen lines.
	 * @return list of screen lines
	 */
	List<AttributedString> getScreenLines();

}
