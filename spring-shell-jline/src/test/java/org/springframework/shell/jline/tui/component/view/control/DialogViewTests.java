/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.control;

import java.time.Duration;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import org.springframework.shell.jline.tui.component.view.control.ButtonView.ButtonViewSelectEvent;
import org.springframework.shell.jline.tui.component.view.control.DialogView.DialogViewCloseEvent;
import org.springframework.shell.jline.tui.component.view.event.MouseEvent;
import org.springframework.shell.jline.tui.component.view.event.MouseHandler.MouseHandlerResult;

import static org.assertj.core.api.Assertions.assertThat;

class DialogViewTests extends AbstractViewTests {

	private DialogView view;

	@Nested
	class Construction {

		@Test
		void constructView() {
			view = new DialogView();

			ButtonView button = new ButtonView("text");
			view = new DialogView(new BoxView(), List.of(button));
		}

	}

	@Nested
	class Events {

		@BeforeEach
		void setup() {
			ButtonView button = new ButtonView("text");
			configure(button);
			view = new DialogView(null, button);
			configure(view);
			view.setRect(0, 0, 10, 10);
		}

		@Test
		void handlesMouseClick() {
			MouseEvent click = mouseClick(1, 6);

			Flux<ButtonViewSelectEvent> actions1 = eventLoop.viewEvents(ButtonViewSelectEvent.class);
			Flux<DialogViewCloseEvent> actions2 = eventLoop.viewEvents(DialogViewCloseEvent.class);
			StepVerifier verifier1 = StepVerifier.create(actions1).expectNextCount(1).thenCancel().verifyLater();
			StepVerifier verifier2 = StepVerifier.create(actions2).expectNextCount(1).thenCancel().verifyLater();

			MouseHandlerResult result = handleMouseClick(view, click);

			assertThat(result).isNotNull().satisfies(r -> assertThat(r.consumed()).isTrue());
			verifier1.verify(Duration.ofSeconds(1));
			verifier2.verify(Duration.ofSeconds(1));
		}

	}

	@Nested
	class Visual {

	}

}
