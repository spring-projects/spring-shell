/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.autoconfigure;

import org.springframework.shell.jline.tui.component.flow.ComponentFlow;

/**
 * Callback interface that can be used to customize a {@link ComponentFlow.Builder}.
 *
 * @author Janne Valkealahti
 */
@FunctionalInterface
public interface ComponentFlowCustomizer {

	/**
	 * Callback to customize a {@link ComponentFlow.Builder} instance.
	 * @param componentFlowBuilder the component flow builder to customize
	 */
	void customize(ComponentFlow.Builder componentFlowBuilder);

}
