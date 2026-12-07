/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.event;

import org.junit.jupiter.api.Test;

import org.springframework.shell.jline.tui.component.view.event.KeyEvent.Key;
import org.springframework.shell.jline.tui.component.view.event.KeyEvent.KeyMask;

import static org.assertj.core.api.Assertions.assertThat;

class KeyEventTests {

	@Test
	void hasCtrl() {
		assertThat(KeyEvent.of(Key.A).hasCtrl()).isFalse();
		assertThat(KeyEvent.of(Key.A | KeyMask.CtrlMask).hasCtrl()).isTrue();
	}

	@Test
	void plainKey() {
		assertThat(KeyEvent.of(Key.A).getPlainKey()).isEqualTo(Key.A);
		assertThat(KeyEvent.of(Key.A | KeyMask.CtrlMask).getPlainKey()).isEqualTo(Key.A);
	}

	@Test
	void isKey() {
		assertThat(KeyEvent.of(Key.A).isKey(Key.A)).isTrue();
		assertThat(KeyEvent.of(Key.A | KeyMask.CtrlMask).isKey(Key.A)).isTrue();
		assertThat(KeyEvent.of(Key.CursorDown).isKey(Key.CursorDown)).isTrue();
		assertThat(KeyEvent.of(Key.CursorLeft).isKey(Key.CursorRight)).isFalse();

	}

	@Test
	void isKey2() {
		assertThat(KeyEvent.of(Key.A).isKey()).isTrue();
		assertThat(KeyEvent.of(Key.Backspace).isKey()).isFalse();

	}

}
