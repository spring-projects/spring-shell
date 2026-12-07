/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.control.cell;

import org.springframework.shell.jline.tui.component.view.control.AbstractControl;
import org.springframework.shell.jline.tui.component.view.screen.Screen;

/**
 * Base implementation of a {@link Cell}.
 *
 * @author Janne Valkealahti
 */
public abstract class AbstractCell<T> extends AbstractControl implements Cell<T> {

	private T item;

	private int style = -1;

	private int foregroundColor = -1;

	private int backgroundColor = -1;

	public AbstractCell(T item) {
		this.item = item;
	}

	@Override
	public T getItem() {
		return item;
	}

	@Override
	public void setItem(T item) {
		this.item = item;
	}

	@Override
	public void setStyle(int style) {
		this.style = style;
	}

	@Override
	public void setForegroundColor(int foregroundColor) {
		this.foregroundColor = foregroundColor;
	}

	@Override
	public void setBackgroundColor(int backgroundColor) {
		this.backgroundColor = backgroundColor;
	}

	public int getStyle() {
		return style;
	}

	public int getForegroundColor() {
		return foregroundColor;
	}

	public int getBackgroundColor() {
		return backgroundColor;
	}

	@Override
	public void draw(Screen screen) {
		drawBackground(screen);
		drawContent(screen);
	}

	protected void drawBackground(Screen screen) {
	}

	protected void drawContent(Screen screen) {
	}

}
