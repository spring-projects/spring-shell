/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.springframework.shell.jline.tui.component.view.control.ProgressView;
import org.springframework.shell.jline.tui.component.view.control.ProgressView.ProgressViewItem;
import org.springframework.shell.jline.tui.geom.HorizontalAlign;

public class ProgressViewSnippets {

	class Dump1 {

		void dump1() {
			// tag::default[]
			ProgressView view = new ProgressView();
			view.start();
			// end::default[]
		}

		void dump2() {
			// tag::allmixedalignandsize[]
			ProgressView view = new ProgressView(ProgressViewItem.ofText(10, HorizontalAlign.LEFT),
					ProgressViewItem.ofSpinner(3, HorizontalAlign.LEFT),
					ProgressViewItem.ofPercent(0, HorizontalAlign.RIGHT));
			view.start();
			// end::allmixedalignandsize[]
		}

	}

}
