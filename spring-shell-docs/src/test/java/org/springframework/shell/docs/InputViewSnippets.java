/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.springframework.shell.jline.tui.component.view.control.InputView;

class InputViewSnippets {

	class Dump1 {

		@SuppressWarnings("unused")
		void dump1() {
			// tag::sample[]
			InputView input = new InputView();
			String text = input.getInputText();
			// end::sample[]
		}

	}

}
