/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.flow;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

import org.jline.utils.AttributedString;

import org.jspecify.annotations.Nullable;
import org.springframework.shell.jline.tui.component.ConfirmationInput.ConfirmationInputContext;
import org.springframework.shell.jline.tui.component.flow.ComponentFlow.BaseBuilder;
import org.springframework.shell.jline.tui.component.flow.ComponentFlow.Builder;

/**
 * Base impl for {@link ConfirmationInputSpec}.
 *
 * @author Janne Valkealahti
 * @author Piotr Olaszewski
 */
public abstract class BaseConfirmationInput extends BaseInput<ConfirmationInputSpec> implements ConfirmationInputSpec {

	private @Nullable String name;

	private @Nullable Boolean defaultValue;

	private @Nullable Boolean resultValue;

	private @Nullable ResultMode resultMode;

	private @Nullable Function<ConfirmationInputContext, List<AttributedString>> renderer;

	private List<Consumer<ConfirmationInputContext>> preHandlers = new ArrayList<>();

	private List<Consumer<ConfirmationInputContext>> postHandlers = new ArrayList<>();

	private boolean storeResult = true;

	private @Nullable String templateLocation;

	private @Nullable Function<ConfirmationInputContext, String> next;

	public BaseConfirmationInput(BaseBuilder builder, String id) {
		super(builder, id);
	}

	@Override
	public ConfirmationInputSpec name(String name) {
		this.name = name;
		return this;
	}

	@Override
	public ConfirmationInputSpec resultValue(Boolean resultValue) {
		this.resultValue = resultValue;
		return this;
	}

	@Override
	public ConfirmationInputSpec resultMode(ResultMode resultMode) {
		this.resultMode = resultMode;
		return this;
	}

	@Override
	public ConfirmationInputSpec defaultValue(Boolean defaultValue) {
		this.defaultValue = defaultValue;
		return this;
	}

	@Override
	public ConfirmationInputSpec renderer(Function<ConfirmationInputContext, List<AttributedString>> renderer) {
		this.renderer = renderer;
		return this;
	}

	@Override
	public ConfirmationInputSpec template(String location) {
		this.templateLocation = location;
		return this;
	}

	@Override
	public ConfirmationInputSpec preHandler(Consumer<ConfirmationInputContext> handler) {
		this.preHandlers.add(handler);
		return this;
	}

	@Override
	public ConfirmationInputSpec postHandler(Consumer<ConfirmationInputContext> handler) {
		this.postHandlers.add(handler);
		return this;
	}

	@Override
	public ConfirmationInputSpec storeResult(boolean store) {
		this.storeResult = store;
		return this;
	}

	@Override
	public ConfirmationInputSpec next(Function<ConfirmationInputContext, String> next) {
		this.next = next;
		return this;
	}

	@Override
	public Builder and() {
		getBuilder().addConfirmationInput(this);
		return getBuilder();
	}

	@Override
	public ConfirmationInputSpec getThis() {
		return this;
	}

	public @Nullable String getName() {
		return name;
	}

	public boolean getDefaultValue() {
		return defaultValue != null ? defaultValue : true;
	}

	public @Nullable Boolean getResultValue() {
		return resultValue;
	}

	public @Nullable ResultMode getResultMode() {
		return resultMode;
	}

	public @Nullable Function<ConfirmationInputContext, List<AttributedString>> getRenderer() {
		return renderer;
	}

	public @Nullable String getTemplateLocation() {
		return templateLocation;
	}

	public List<Consumer<ConfirmationInputContext>> getPreHandlers() {
		return preHandlers;
	}

	public List<Consumer<ConfirmationInputContext>> getPostHandlers() {
		return postHandlers;
	}

	public boolean isStoreResult() {
		return storeResult;
	}

	public @Nullable Function<ConfirmationInputContext, String> getNext() {
		return next;
	}

}