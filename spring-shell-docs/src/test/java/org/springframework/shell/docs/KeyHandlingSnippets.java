/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.springframework.shell.jline.tui.component.view.event.EventLoop;
import org.springframework.shell.jline.tui.component.view.event.KeyEvent;

class KeyHandlingSnippets {

	EventLoop eventLoop;

	void dump1() {
		// tag::sample[]
		eventLoop.keyEvents().subscribe((KeyEvent event) -> {
			// do something with key event
		});
		// end::sample[]
	}

}
