/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.control;

import org.jspecify.annotations.Nullable;
import org.springframework.shell.jline.tui.component.view.control.cell.Cell;
import org.springframework.shell.jline.tui.component.view.screen.Screen;
import org.springframework.shell.jline.tui.geom.Rectangle;
import org.springframework.shell.jline.tui.style.ThemeResolver;

/**
 * Base interface for all controls. {@link Control} is able to define a {@link Rectangle}
 * it is bound to and draw into a {@link Screen}.
 *
 * @author Janne Valkealahti
 * @author Piotr Olaszewski
 * @see View
 * @see Cell
 */
public interface Control {

	/**
	 * Draw {@link Control} into a {@link Screen}.
	 * @param screen the screen
	 */
	void draw(Screen screen);

	/**
	 * Gets rectanle of a bounded box for this {@link View}.
	 * @return the rectanle of a bounded box
	 */
	Rectangle getRect();

	/**
	 * Sets bounds where this {@link Control} should operate.
	 * @param x a x coord of a bounded box
	 * @param y an y coord of a bounded box
	 * @param width a width of a bounded box
	 * @param height a height of a bounded box
	 */
	void setRect(int x, int y, int width, int height);

	/**
	 * Sets a {@link ThemeResolver}.
	 * @param themeResolver the theme resolver
	 */
	void setThemeResolver(@Nullable ThemeResolver themeResolver);

	/**
	 * Sets a theme name to use.
	 * @param themeName the theme name
	 */
	void setThemeName(@Nullable String themeName);

}
