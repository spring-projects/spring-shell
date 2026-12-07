/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.springframework.shell.jline.tui.component.view.control.BoxView;
import org.springframework.shell.jline.tui.component.view.control.GridView;

class GridViewSnippets {

	class Dump1 {

		void dump1() {
			// tag::snippet1[]
			GridView grid = new GridView();
			grid.setShowBorders(true);
			grid.setRowSize(0, 0);
			grid.setColumnSize(0, 0);

			grid.addItem(new BoxView(), 0, 0, 1, 1, 0, 0);
			grid.addItem(new BoxView(), 0, 1, 1, 1, 0, 0);
			grid.addItem(new BoxView(), 1, 0, 1, 1, 0, 0);
			grid.addItem(new BoxView(), 1, 1, 1, 1, 0, 0);
			// end::snippet1[]
		}

	}

}
