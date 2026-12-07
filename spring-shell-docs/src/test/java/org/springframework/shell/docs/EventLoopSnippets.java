/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.jline.terminal.Terminal;
import reactor.core.publisher.Flux;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.Message;
import org.springframework.shell.jline.tui.component.view.TerminalUI;
import org.springframework.shell.jline.tui.component.view.event.EventLoop;

class EventLoopSnippets {

	class Dump1 {

		@Autowired
		Terminal terminal;

		void events() {
			// tag::plainevents[]
			TerminalUI ui = new TerminalUI(terminal);
			EventLoop eventLoop = ui.getEventLoop();
			Flux<? extends Message<?>> events = eventLoop.events();
			events.subscribe();
			// end::plainevents[]
		}

		void keyEvents() {
			// tag::keyevents[]
			TerminalUI ui = new TerminalUI(terminal);
			EventLoop eventLoop = ui.getEventLoop();
			eventLoop.keyEvents().doOnNext(event -> {
				// do something with key event
			}).subscribe();
			// end::keyevents[]
		}

		void onDestroy() {
			// tag::ondestroy[]
			TerminalUI ui = new TerminalUI(terminal);
			EventLoop eventLoop = ui.getEventLoop();
			eventLoop.onDestroy(eventLoop.events().subscribe());
			// end::ondestroy[]
		}

	}

}
