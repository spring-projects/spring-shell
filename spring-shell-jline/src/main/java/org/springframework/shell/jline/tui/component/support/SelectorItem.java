/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.support;

import org.jspecify.annotations.Nullable;
import org.springframework.util.StringUtils;

/**
 * @author Piotr Olaszewski
 */
public interface SelectorItem<T> extends Nameable, Matchable, Enableable, Selectable, Itemable<T> {

	static <T> SelectorItem<T> of(String name, T item) {
		return of(name, item, true, false);
	}

	static <T> SelectorItem<T> of(String name, T item, boolean enabled, boolean selected) {
		return new SelectorItemWrapper<T>(name, item, enabled, selected);
	}

	public static class SelectorItemWrapper<T> implements SelectorItem<T> {

		private String name;

		private boolean enabled;

		private T item;

		private boolean selected;

		public SelectorItemWrapper(String name, T item) {
			this(name, item, true, false);
		}

		public SelectorItemWrapper(String name, T item, boolean enabled, boolean selected) {
			this.name = name;
			this.item = item;
			this.enabled = enabled;
			this.selected = selected;
		}

		@Override
		public String getName() {
			return name;
		}

		@Override
		public boolean matches(@Nullable String match) {
			if (!StringUtils.hasText(match)) {
				return true;
			}
			return name.toLowerCase().contains(match.toLowerCase());
		}

		@Override
		public boolean isEnabled() {
			return enabled;
		}

		@Override
		public T getItem() {
			return item;
		}

		@Override
		public boolean isSelected() {
			return selected;
		}

	}

}
