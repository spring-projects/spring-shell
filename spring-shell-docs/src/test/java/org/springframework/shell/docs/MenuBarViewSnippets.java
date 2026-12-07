/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.springframework.shell.jline.tui.component.view.control.MenuBarView;
import org.springframework.shell.jline.tui.component.view.control.MenuBarView.MenuBarItem;
import org.springframework.shell.jline.tui.component.view.control.MenuView.MenuItem;
import org.springframework.shell.jline.tui.component.view.control.MenuView.MenuItemCheckStyle;
import org.springframework.shell.jline.tui.component.view.event.KeyEvent.Key;
import org.springframework.shell.jline.tui.component.view.event.KeyEvent.KeyMask;

public class MenuBarViewSnippets {

	class Dump1 {

		@SuppressWarnings("unused")
		void dump1() {
			// tag::snippet1[]
			Runnable quitAction = () -> {
			};
			Runnable aboutAction = () -> {
			};
			MenuBarView menuBar = MenuBarView.of(
					MenuBarItem.of("File", MenuItem.of("Quit", MenuItemCheckStyle.NOCHECK, quitAction))
						.setHotKey(Key.f | KeyMask.AltMask),
					MenuBarItem.of("Help", MenuItem.of("About", MenuItemCheckStyle.NOCHECK, aboutAction)));
			// end::snippet1[]
		}

	}

}
