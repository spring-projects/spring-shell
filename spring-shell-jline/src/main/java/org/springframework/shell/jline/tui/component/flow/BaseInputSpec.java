/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.flow;

/**
 * Base spec for other specs.
 *
 * @author Janne Valkealahti
 */
public interface BaseInputSpec<T extends BaseInputSpec<T>> {

	/**
	 * Sets order of this component.
	 * @param order the order
	 * @return a builder
	 */
	T order(int order);

	/**
	 * Usual this trick to get typed child.
	 * @return a builder
	 */
	T getThis();

}