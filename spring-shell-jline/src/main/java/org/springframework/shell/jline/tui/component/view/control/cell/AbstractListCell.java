/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.control.cell;

import org.jspecify.annotations.Nullable;
import org.springframework.shell.jline.tui.component.view.control.ListView.ItemStyle;
import org.springframework.shell.jline.tui.component.view.screen.Screen;
import org.springframework.shell.jline.tui.component.view.screen.Screen.Writer;
import org.springframework.shell.jline.tui.geom.Rectangle;
import org.springframework.shell.jline.tui.style.StyleSettings;
import org.springframework.util.StringUtils;

/**
 * Base implementation of a {@link ListCell}.
 *
 * @author Janne Valkealahti
 * @author Piotr Olaszewski
 */
public abstract class AbstractListCell<T> extends AbstractCell<T> implements ListCell<T> {

	private @Nullable ItemStyle itemStyle;

	private boolean selected;

	public AbstractListCell(T item) {
		super(item);
	}

	public AbstractListCell(T item, ItemStyle itemStyle) {
		super(item);
		this.itemStyle = itemStyle;
	}

	protected String getText() {
		return getItem().toString();
	}

	protected @Nullable String getIndicator() {
		if (getItemStyle() == ItemStyle.CHECKED || getItemStyle() == ItemStyle.RADIO) {
			return selected ? "[x]" : "[ ]";
		}
		return null;
	}

	protected String getBackgroundStyle() {
		return StyleSettings.TAG_BACKGROUND;
	}

	@Override
	protected void drawBackground(Screen screen) {
		Rectangle rect = getRect();
		int bgColor = resolveThemeBackground(getBackgroundStyle(), getBackgroundColor(), -1);
		if (bgColor > -1) {
			screen.writerBuilder().build().background(rect, bgColor);
		}
	}

	@Override
	protected void drawContent(Screen screen) {
		String indicator = getIndicator();
		String text = null;
		if (StringUtils.hasText(indicator)) {
			text = String.format("%s %s", indicator, getText());
		}
		else {
			text = getText();
		}
		Rectangle rect = getRect();
		Writer writer = screen.writerBuilder().style(getStyle()).color(getForegroundColor()).build();
		writer.text(text, rect.x(), rect.y());
	}

	@Override
	public void setItemStyle(ItemStyle itemStyle) {
		this.itemStyle = itemStyle;
	}

	public @Nullable ItemStyle getItemStyle() {
		return itemStyle;
	}

	@Override
	public void setSelected(boolean selected) {
		this.selected = selected;
	}

	public boolean isSelected() {
		return selected;
	}

}
