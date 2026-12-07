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
import org.springframework.shell.jline.tui.component.NumberInput.NumberInputContext;
import org.springframework.shell.jline.tui.component.flow.ComponentFlow.BaseBuilder;
import org.springframework.shell.jline.tui.component.flow.ComponentFlow.Builder;

/**
 * Base impl for {@link NumberInputSpec}.
 *
 * @author Nicola Di Falco
 */
public abstract class BaseNumberInput extends BaseInput<NumberInputSpec> implements NumberInputSpec {

	private @Nullable String name;

	private @Nullable Number resultValue;

	private @Nullable ResultMode resultMode;

	private @Nullable Number defaultValue;

	private Class<? extends Number> clazz = Integer.class;

	private boolean required = false;

	private @Nullable Function<NumberInputContext, List<AttributedString>> renderer;

	private final List<Consumer<NumberInputContext>> preHandlers = new ArrayList<>();

	private final List<Consumer<NumberInputContext>> postHandlers = new ArrayList<>();

	private boolean storeResult = true;

	private @Nullable String templateLocation;

	private @Nullable Function<NumberInputContext, String> next;

	protected BaseNumberInput(BaseBuilder builder, String id) {
		super(builder, id);
	}

	@Override
	public NumberInputSpec name(String name) {
		this.name = name;
		return this;
	}

	@Override
	public NumberInputSpec resultValue(Number resultValue) {
		this.resultValue = resultValue;
		return this;
	}

	@Override
	public NumberInputSpec resultMode(ResultMode resultMode) {
		this.resultMode = resultMode;
		return this;
	}

	@Override
	public NumberInputSpec defaultValue(Number defaultValue) {
		this.defaultValue = defaultValue;
		return this;
	}

	@Override
	public NumberInputSpec numberClass(Class<? extends Number> clazz) {
		this.clazz = clazz;
		return this;
	}

	@Override
	public NumberInputSpec required() {
		this.required = true;
		return this;
	}

	@Override
	public NumberInputSpec renderer(Function<NumberInputContext, List<AttributedString>> renderer) {
		this.renderer = renderer;
		return this;
	}

	@Override
	public NumberInputSpec template(String location) {
		this.templateLocation = location;
		return this;
	}

	@Override
	public NumberInputSpec preHandler(Consumer<NumberInputContext> handler) {
		this.preHandlers.add(handler);
		return this;
	}

	@Override
	public NumberInputSpec postHandler(Consumer<NumberInputContext> handler) {
		this.postHandlers.add(handler);
		return this;
	}

	@Override
	public NumberInputSpec storeResult(boolean store) {
		this.storeResult = store;
		return this;
	}

	@Override
	public NumberInputSpec next(Function<NumberInputContext, String> next) {
		this.next = next;
		return this;
	}

	@Override
	public Builder and() {
		getBuilder().addNumberInput(this);
		return getBuilder();
	}

	@Override
	public NumberInputSpec getThis() {
		return this;
	}

	public @Nullable String getName() {
		return name;
	}

	public @Nullable Number getResultValue() {
		return resultValue;
	}

	public @Nullable ResultMode getResultMode() {
		return resultMode;
	}

	public @Nullable Number getDefaultValue() {
		return defaultValue;
	}

	public Class<? extends Number> getNumberClass() {
		return clazz;
	}

	public boolean isRequired() {
		return required;
	}

	public @Nullable Function<NumberInputContext, List<AttributedString>> getRenderer() {
		return renderer;
	}

	public @Nullable String getTemplateLocation() {
		return templateLocation;
	}

	public List<Consumer<NumberInputContext>> getPreHandlers() {
		return preHandlers;
	}

	public List<Consumer<NumberInputContext>> getPostHandlers() {
		return postHandlers;
	}

	public boolean isStoreResult() {
		return storeResult;
	}

	public @Nullable Function<NumberInputContext, String> getNext() {
		return next;
	}

}
