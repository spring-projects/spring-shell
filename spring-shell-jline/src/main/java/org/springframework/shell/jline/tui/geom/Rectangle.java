/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.geom;

/**
 * Record representing coordinates {@code x}, {@code y} and its {@code width} and
 * {@code height}.
 */
public record Rectangle(int x, int y, int width, int height) {

	public boolean contains(int X, int Y) {
		int w = this.width;
		int h = this.height;
		if ((w | h) < 0) {
			return false;
		}
		int x = this.x;
		int y = this.y;
		if (X < x || Y < y) {
			return false;
		}
		w += x;
		h += y;
		return ((w < x || w > X) && (h < y || h > Y));
	}

	/**
	 * Determines whether the {@code Rectangle} is empty. When the {@code Rectangle} is
	 * empty, it encloses no area.
	 * @return {@code true} if the {@code Rectangle} is empty; {@code false} otherwise.
	 */
	public boolean isEmpty() {
		return width <= 0 || height <= 0;
	}
}
