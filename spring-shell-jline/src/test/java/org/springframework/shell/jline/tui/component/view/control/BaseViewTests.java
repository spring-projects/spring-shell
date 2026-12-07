/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.control;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import org.springframework.shell.jline.tui.component.view.event.MouseHandler.MouseHandlerResult;
import org.springframework.shell.jline.tui.component.view.screen.Screen;

import static org.assertj.core.api.Assertions.assertThat;

class BaseViewTests extends AbstractViewTests {

	TestView view;

	@Nested
	class Mouse {

		@BeforeEach
		void setup() {
			view = new TestView();
			configure(view);
		}

		@Test
		void clickInBounds() {
			view.setRect(0, 0, 80, 24);
			MouseHandlerResult result = handleMouseClick(view, 0, 0);
			assertThat(result).isNotNull().satisfies(r -> {
				assertThat(r.consumed()).isFalse();
				assertThat(r.focus()).isEqualTo(view);
				assertThat(r.capture()).isEqualTo(view);
			});
		}

		@Test
		void clickOutOfBounds() {
			view.setRect(0, 0, 80, 24);
			MouseHandlerResult result = handleMouseClick(view, 100, 100);
			assertThat(result).isNotNull().satisfies(r -> {
				assertThat(r.consumed()).isFalse();
				assertThat(r.focus()).isNull();
				assertThat(r.capture()).isEqualTo(view);
			});
		}

	}

	private static class TestView extends AbstractView {

		@Override
		protected void drawInternal(Screen screen) {
		}

	}

}
