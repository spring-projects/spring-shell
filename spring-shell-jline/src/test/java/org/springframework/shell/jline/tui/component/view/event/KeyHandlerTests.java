/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.event;

import org.junit.jupiter.api.Test;

import org.springframework.shell.jline.tui.component.view.event.KeyEvent.Key;
import org.springframework.shell.jline.tui.component.view.event.KeyHandler.KeyHandlerArgs;

import static org.assertj.core.api.Assertions.assertThat;

class KeyHandlerTests {

	private static final KeyEvent EVENT = KeyEvent.of(Key.x);

	private static final KeyHandlerArgs ARGS = KeyHandler.argsOf(EVENT);

	@Test
	void handlesOtherIfThisConsumes() {
		TestKeyHandler h1 = new TestKeyHandler(true);
		TestKeyHandler h2 = new TestKeyHandler(false);
		KeyHandler composed = h1.thenIfConsumed(h2);
		composed.handle(ARGS);
		assertThat(h1.calls).isEqualTo(1);
		assertThat(h2.calls).isEqualTo(1);
	}

	@Test
	void doesNotHandlesOtherIfThisDoesNotConsume() {
		TestKeyHandler h1 = new TestKeyHandler(true);
		TestKeyHandler h2 = new TestKeyHandler(false);
		KeyHandler composed = h2.thenIfConsumed(h1);
		composed.handle(ARGS);
		assertThat(h1.calls).isZero();
		assertThat(h2.calls).isEqualTo(1);
	}

	@Test
	void handlesOtherIfThisDoesNotConsume() {
		TestKeyHandler h1 = new TestKeyHandler(true);
		TestKeyHandler h2 = new TestKeyHandler(false);
		KeyHandler composed = h2.thenIfNotConsumed(h1);
		composed.handle(ARGS);
		assertThat(h1.calls).isEqualTo(1);
		assertThat(h2.calls).isEqualTo(1);
	}

	private static class TestKeyHandler implements KeyHandler {

		boolean willConsume;

		int calls;

		TestKeyHandler(boolean willConsume) {
			this.willConsume = willConsume;
		}

		@Override
		public KeyHandlerResult handle(KeyHandlerArgs args) {
			calls++;
			return KeyHandler.resultOf(args.event(), willConsume, null);
		}

	}

}
