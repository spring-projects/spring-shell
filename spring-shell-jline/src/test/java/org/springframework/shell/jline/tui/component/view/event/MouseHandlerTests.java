/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.event;

import org.junit.jupiter.api.Test;

import org.springframework.shell.jline.tui.component.view.event.MouseHandler.MouseHandlerArgs;

import static org.assertj.core.api.Assertions.assertThat;

class MouseHandlerTests {

	private static final MouseEvent EVENT = MouseEvent.of(0, 0, 0);

	private static final MouseHandlerArgs ARGS = MouseHandler.argsOf(EVENT);

	@Test
	void handlesOtherIfThisConsumes() {
		TestMouseHandler h1 = new TestMouseHandler(true);
		TestMouseHandler h2 = new TestMouseHandler(false);
		MouseHandler composed = h1.thenIfConsumed(h2);
		composed.handle(ARGS);
		assertThat(h1.calls).isEqualTo(1);
		assertThat(h2.calls).isEqualTo(1);
	}

	@Test
	void doesNotHandlesOtherIfThisDoesNotConsume() {
		TestMouseHandler h1 = new TestMouseHandler(true);
		TestMouseHandler h2 = new TestMouseHandler(false);
		MouseHandler composed = h2.thenIfConsumed(h1);
		composed.handle(ARGS);
		assertThat(h1.calls).isZero();
		assertThat(h2.calls).isEqualTo(1);
	}

	@Test
	void handlesOtherIfThisDoesNotConsume() {
		TestMouseHandler h1 = new TestMouseHandler(true);
		TestMouseHandler h2 = new TestMouseHandler(false);
		MouseHandler composed = h2.thenIfNotConsumed(h1);
		composed.handle(ARGS);
		assertThat(h1.calls).isEqualTo(1);
		assertThat(h2.calls).isEqualTo(1);
	}

	private static class TestMouseHandler implements MouseHandler {

		boolean willConsume;

		int calls;

		TestMouseHandler(boolean willConsume) {
			this.willConsume = willConsume;
		}

		@Override
		public MouseHandlerResult handle(MouseHandlerArgs args) {
			calls++;
			return MouseHandler.resultOf(args.event(), willConsume, null, null);
		}

	}

}
