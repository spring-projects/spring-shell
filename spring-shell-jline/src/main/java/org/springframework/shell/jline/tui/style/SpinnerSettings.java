/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.style;

import org.springframework.shell.jline.tui.component.view.control.Spinner;

/**
 * Base class defining a settings for spinners.
 *
 * @author Janne Valkealahti
 */
public abstract class SpinnerSettings {

	/**
	 * Spinner with line characters.
	 */
	public final static String TAG_LINE = "line";

	/**
	 * Spinner with dot characters.
	 */
	public final static String TAG_DOT = "dot";

	public Spinner line() {
		return Spinner.of(Spinner.LINE1, 130);
	}

	public Spinner dot() {
		return Spinner.of(Spinner.DOTS1, 80);
	}

	public Spinner resolveTag(String tag) {
		switch (tag) {
			case TAG_LINE:
				return line();
			case TAG_DOT:
				return dot();
		}
		throw new IllegalArgumentException(String.format("Unknown tag '%s'", tag));
	}

	public static String[] tags() {
		return new String[] { TAG_LINE, TAG_DOT, };
	}

	public static SpinnerSettings defaults() {
		return new DefaultSpinnerSettings();
	}

	public static SpinnerSettings dump() {
		return new DumpSpinnerSettings();
	}

	private static class DefaultSpinnerSettings extends SpinnerSettings {

	}

	private static class DumpSpinnerSettings extends SpinnerSettings {

		@Override
		public Spinner dot() {
			return Spinner.of(Spinner.DOTS14, 200);
		}

	}

}
