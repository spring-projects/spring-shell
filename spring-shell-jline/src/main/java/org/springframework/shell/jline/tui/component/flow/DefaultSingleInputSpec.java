/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.flow;

import org.springframework.shell.jline.tui.component.flow.ComponentFlow.BaseBuilder;

/**
 * Default impl for {@link BaseSingleItemSelector}.
 *
 * @author Janne Valkealahti
 */
public class DefaultSingleInputSpec extends BaseSingleItemSelector {

	public DefaultSingleInputSpec(BaseBuilder builder, String id) {
		super(builder, id);
	}

}