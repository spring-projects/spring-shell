/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.event;

public record MouseBindingConsumerArgs(MouseBindingConsumer consumer, MouseEvent event) {
}
