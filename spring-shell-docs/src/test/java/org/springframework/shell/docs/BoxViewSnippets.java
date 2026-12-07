/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.springframework.shell.jline.tui.component.view.control.BoxView;

class BoxViewSnippets {

	class Dump1 {

		void dump1() {
			// tag::sample[]
			BoxView view = new BoxView();
			view.setDrawFunction((screen, rect) -> {
				screen.writerBuilder().build().text("hi", 0, 0);
				return rect;
			});
			// end::sample[]
		}

	}

}
