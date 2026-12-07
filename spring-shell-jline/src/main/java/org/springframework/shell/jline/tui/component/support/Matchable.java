/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.support;

import org.jspecify.annotations.Nullable;

/**
 * @author Piotr Olaszewski
 */
public interface Matchable {

	boolean matches(@Nullable String match);

}
