/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

/**
 * A cell sizing strategy that forces a fixed width, expressed in number of characters.
 *
 * @author Eric Bottard
 */
public class AbsoluteWidthSizeConstraints implements SizeConstraints {

	private final int width;

	public AbsoluteWidthSizeConstraints(int width) {
		this.width = width;
	}

	@Override
	public Extent width(String[] raw, int previous, int tableWidth) {
		return new Extent(width, width);
	}

}
