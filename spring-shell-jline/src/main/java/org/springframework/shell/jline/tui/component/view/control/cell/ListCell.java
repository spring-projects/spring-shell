/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.control.cell;

import org.springframework.shell.jline.tui.component.view.control.ListView.ItemStyle;

/**
 * Extension of a {@link Cell} to make it aware of an item style and selection state.
 *
 * @author Janne Valkealahti
 */
public interface ListCell<T> extends Cell<T> {

	/**
	 * Set {@link ItemStyle}.
	 * @param itemStyle the item style
	 */
	void setItemStyle(ItemStyle itemStyle);

	/**
	 * Set selection state.
	 * @param selected the selection state
	 */
	void setSelected(boolean selected);

	/**
	 * Helper method to build a {@code ListCell}.
	 * @param item the item
	 * @param itemStyle the item style
	 * @return a default list cell
	 */
	static <T> ListCell<T> of(T item, ItemStyle itemStyle) {
		return new DefaultListCell<T>(item, itemStyle);
	}

	static class DefaultListCell<T> extends AbstractListCell<T> {

		DefaultListCell(T item, ItemStyle itemStyle) {
			super(item, itemStyle);
		}

	}

}
