/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.control;

import org.junit.jupiter.api.Test;

import org.springframework.shell.jline.tui.component.view.event.MouseEvent;
import org.springframework.shell.jline.tui.component.view.event.MouseHandler;
import org.springframework.shell.jline.tui.component.view.event.MouseHandler.MouseHandlerResult;

import static org.assertj.core.api.Assertions.assertThat;

class BoxViewTests extends AbstractViewTests {

	@Test
	void hasBorder() {
		BoxView view = new BoxView();
		view.setShowBorder(true);
		view.setRect(0, 0, 80, 24);
		view.draw(screen24x80);
		assertThat(forScreen(screen24x80)).hasBorder(0, 0, 80, 24);

		BoxView view2 = new BoxView();
		view2.setShowBorder(true);
		view2.setRect(0, 0, 10, 7);
		view2.draw(screen7x10);
		assertThat(forScreen(screen7x10)).hasBorder(0, 0, 10, 7);
	}

	@Test
	void hasNoBorder() {
		BoxView view = new BoxView();
		view.setShowBorder(false);
		view.setRect(0, 0, 80, 24);
		view.draw(screen24x80);
		assertThat(forScreen(screen24x80)).hasNoBorder(0, 0, 80, 24);
	}

	@Test
	void hasTitle() {
		BoxView view = new BoxView();
		view.setShowBorder(true);
		view.setTitle("title");
		view.setRect(0, 0, 80, 24);
		view.draw(screen24x80);
		assertThat(forScreen(screen24x80)).hasHorizontalText("title", 1, 0, 5);
	}

	@Test
	void hasNoTitleWhenNoBorder() {
		BoxView view = new BoxView();
		view.setShowBorder(false);
		view.setTitle("title");
		view.setRect(0, 0, 80, 24);
		view.draw(screen24x80);
		assertThat(forScreen(screen24x80)).hasNoHorizontalText("title", 0, 1, 5);
	}

	@Test
	void mouseClickInBounds() {
		BoxView view = new BoxView();
		configure(view);
		view.setRect(0, 0, 80, 24);
		MouseEvent event = mouseClick(0, 0);
		MouseHandlerResult result = view.getMouseHandler().handle(MouseHandler.argsOf(event));
		assertThat(result).isNotNull().satisfies(r -> {
			assertThat(r.event()).isEqualTo(event);
			assertThat(r.capture()).isEqualTo(view);
		});
	}

	@Test
	void mouseClickOutOfBounds() {
		BoxView view = new BoxView();
		view.setRect(0, 0, 80, 24);
		MouseEvent event = mouseClick(100, 100);
		MouseHandlerResult result = view.getMouseHandler().handle(MouseHandler.argsOf(event));
		assertThat(result).isNotNull().satisfies(r -> {
			assertThat(r.event()).isEqualTo(event);
			assertThat(r.consumed()).isFalse();
			assertThat(r.focus()).isNull();
			assertThat(r.capture()).isEqualTo(view);
		});
	}

}
