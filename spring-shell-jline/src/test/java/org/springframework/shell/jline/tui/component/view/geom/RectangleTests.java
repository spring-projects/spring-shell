/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.geom;

import org.junit.jupiter.api.Test;

import org.springframework.shell.jline.tui.geom.Rectangle;

import static org.assertj.core.api.Assertions.assertThat;

class RectangleTests {

	@Test
	void isEmpty() {
		Rectangle rect = new Rectangle(0, 0, 0, 0);
		assertThat(rect.isEmpty()).isTrue();
		rect = new Rectangle(1, 0, 0, 0);
		assertThat(rect.isEmpty()).isTrue();
		rect = new Rectangle(0, 1, 0, 0);
		assertThat(rect.isEmpty()).isTrue();
		rect = new Rectangle(1, 1, 0, 0);
		assertThat(rect.isEmpty()).isTrue();
		rect = new Rectangle(0, 0, 1, 0);
		assertThat(rect.isEmpty()).isTrue();
		rect = new Rectangle(0, 0, 0, 1);
		assertThat(rect.isEmpty()).isTrue();
		rect = new Rectangle(1, 1, 1, 1);
		assertThat(rect.isEmpty()).isFalse();
	}

}
