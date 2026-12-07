/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.event;

import org.junit.jupiter.api.Test;

import org.springframework.shell.jline.tui.component.view.event.MouseEvent.Button;
import org.springframework.shell.jline.tui.component.view.event.MouseEvent.Modifier;
import org.springframework.shell.jline.tui.component.view.event.MouseEvent.Type;

import static org.assertj.core.api.Assertions.assertThat;

class MouseEventTests {

	@Test
	void hasType() {
		assertThat(MouseEvent.of(0, 0, 0).hasType()).isFalse();

		assertThat(MouseEvent.of(0, 0, Modifier.Shift).hasType()).isFalse();
		assertThat(MouseEvent.of(0, 0, Modifier.Alt).hasType()).isFalse();
		assertThat(MouseEvent.of(0, 0, Modifier.Control).hasType()).isFalse();

		assertThat(MouseEvent.of(0, 0, Type.Released).hasType()).isTrue();
		assertThat(MouseEvent.of(0, 0, Type.Pressed).hasType()).isTrue();
		assertThat(MouseEvent.of(0, 0, Type.Wheel).hasType()).isTrue();
		assertThat(MouseEvent.of(0, 0, Type.Moved).hasType()).isTrue();
		assertThat(MouseEvent.of(0, 0, Type.Dragged).hasType()).isTrue();

		assertThat(MouseEvent.of(0, 0, Button.Button1).hasType()).isFalse();
		assertThat(MouseEvent.of(0, 0, Button.Button2).hasType()).isFalse();
		assertThat(MouseEvent.of(0, 0, Button.Button3).hasType()).isFalse();

		assertThat(MouseEvent.of(0, 0, Button.Button3 | Modifier.Control).hasType()).isFalse();
		assertThat(MouseEvent.of(0, 0, Modifier.Shift | Type.Dragged).hasType()).isTrue();
	}

	@Test
	void hasButton() {
		assertThat(MouseEvent.of(0, 0, 0).hasButton()).isFalse();

		assertThat(MouseEvent.of(0, 0, Modifier.Shift).hasButton()).isFalse();
		assertThat(MouseEvent.of(0, 0, Modifier.Alt).hasButton()).isFalse();
		assertThat(MouseEvent.of(0, 0, Modifier.Control).hasButton()).isFalse();

		assertThat(MouseEvent.of(0, 0, Type.Released).hasButton()).isFalse();
		assertThat(MouseEvent.of(0, 0, Type.Pressed).hasButton()).isFalse();
		assertThat(MouseEvent.of(0, 0, Type.Wheel).hasButton()).isFalse();
		assertThat(MouseEvent.of(0, 0, Type.Moved).hasButton()).isFalse();
		assertThat(MouseEvent.of(0, 0, Type.Dragged).hasButton()).isFalse();

		assertThat(MouseEvent.of(0, 0, Button.Button1).hasButton()).isTrue();
		assertThat(MouseEvent.of(0, 0, Button.Button2).hasButton()).isTrue();
		assertThat(MouseEvent.of(0, 0, Button.Button3).hasButton()).isTrue();

		assertThat(MouseEvent.of(0, 0, Button.Button3 | Modifier.Control).hasButton()).isTrue();
		assertThat(MouseEvent.of(0, 0, Modifier.Shift | Type.Dragged).hasButton()).isFalse();
	}

	@Test
	void hasModifier() {
		assertThat(MouseEvent.of(0, 0, 0).hasModifier()).isFalse();

		assertThat(MouseEvent.of(0, 0, Modifier.Shift).hasModifier()).isTrue();
		assertThat(MouseEvent.of(0, 0, Modifier.Alt).hasModifier()).isTrue();
		assertThat(MouseEvent.of(0, 0, Modifier.Control).hasModifier()).isTrue();

		assertThat(MouseEvent.of(0, 0, Type.Released).hasModifier()).isFalse();
		assertThat(MouseEvent.of(0, 0, Type.Pressed).hasModifier()).isFalse();
		assertThat(MouseEvent.of(0, 0, Type.Wheel).hasModifier()).isFalse();
		assertThat(MouseEvent.of(0, 0, Type.Moved).hasModifier()).isFalse();
		assertThat(MouseEvent.of(0, 0, Type.Dragged).hasModifier()).isFalse();

		assertThat(MouseEvent.of(0, 0, Button.Button1).hasModifier()).isFalse();
		assertThat(MouseEvent.of(0, 0, Button.Button2).hasModifier()).isFalse();
		assertThat(MouseEvent.of(0, 0, Button.Button3).hasModifier()).isFalse();

		assertThat(MouseEvent.of(0, 0, Button.Button3 | Type.Dragged).hasModifier()).isFalse();
		assertThat(MouseEvent.of(0, 0, Modifier.Shift | Type.Dragged).hasModifier()).isTrue();
	}

	@Test
	void testBaseIdeas() {
		assertThat(MouseEvent.of(0, 0, Modifier.Shift).has(Modifier.Shift)).isTrue();
		assertThat(MouseEvent.of(0, 0, Modifier.Shift).has(Modifier.Alt)).isFalse();
	}

}
