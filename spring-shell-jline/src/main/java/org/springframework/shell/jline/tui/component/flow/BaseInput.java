/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.flow;

import org.springframework.core.Ordered;
import org.springframework.shell.jline.tui.component.flow.ComponentFlow.BaseBuilder;

/**
 * Base impl for specs.
 *
 * @author Janne Valkealahti
 */
public abstract class BaseInput<T extends BaseInputSpec<T>> implements Ordered, BaseInputSpec<T> {

	private final BaseBuilder builder;

	private final String id;

	private int order;

	BaseInput(BaseBuilder builder, String id) {
		this.builder = builder;
		this.id = id;
	}

	@Override
	public int getOrder() {
		return order;
	}

	public void setOrder(int order) {
		this.order = order;
	}

	@Override
	public T order(int order) {
		this.order = order;
		return getThis();
	}

	public BaseBuilder getBuilder() {
		return builder;
	}

	public String getId() {
		return id;
	}

}