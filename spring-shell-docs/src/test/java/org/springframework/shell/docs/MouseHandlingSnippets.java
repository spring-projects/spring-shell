/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.springframework.shell.jline.tui.component.view.event.EventLoop;
import org.springframework.shell.jline.tui.component.view.event.MouseEvent;

class MouseHandlingSnippets {

	EventLoop eventLoop;

	void dump1() {
		// tag::sample[]
		eventLoop.mouseEvents().subscribe((MouseEvent event) -> {
			// do something with mouse event
		});
		// end::sample[]
	}

}
