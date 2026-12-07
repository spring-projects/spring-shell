/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.springframework.shell.jline.tui.component.view.control.ButtonView;

class ButtonViewSnippets {

	class Dump1 {

		void dump1() {
			// tag::sample[]
			ButtonView view = new ButtonView();
			view.setText("text");
			view.setAction(() -> {
				// do something when selected
			});
			// end::sample[]
		}

	}

}
