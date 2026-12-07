/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.control;

import org.jspecify.annotations.Nullable;
import org.springframework.shell.jline.tui.component.view.event.KeyEvent.Key;
import org.springframework.shell.jline.tui.component.message.ShellMessageBuilder;
import org.springframework.shell.jline.tui.component.view.event.KeyHandler;
import org.springframework.shell.jline.tui.component.view.event.MouseEvent;
import org.springframework.shell.jline.tui.component.view.event.MouseHandler;
import org.springframework.shell.jline.tui.component.view.screen.Screen;
import org.springframework.shell.jline.tui.component.view.screen.Screen.Writer;
import org.springframework.shell.jline.tui.geom.Dimension;
import org.springframework.shell.jline.tui.geom.HorizontalAlign;
import org.springframework.shell.jline.tui.geom.Rectangle;
import org.springframework.shell.jline.tui.geom.VerticalAlign;
import org.springframework.shell.jline.tui.style.StyleSettings;

/**
 * {@code ButtonView} is a {@link View} with border and text acting as a button.
 *
 * @author Janne Valkealahti
 * @author Piotr Olaszewski
 */
public class ButtonView extends BoxView {

	private @Nullable String text;

	private @Nullable Runnable action;

	public ButtonView() {
		this(null, null);
	}

	public ButtonView(@Nullable String text) {
		this(text, null);
	}

	public ButtonView(@Nullable String text, @Nullable Runnable action) {
		this.text = text;
		this.action = action;
	}

	@Override
	protected void initInternal() {
		registerKeyBinding(Key.Enter, () -> keySelect());
		registerMouseBinding(MouseEvent.Type.Released | MouseEvent.Button.Button1, event -> mouseSelect(event));
	}

	@Override
	public KeyHandler getKeyHandler() {
		return super.getKeyHandler();
	}

	@Override
	public MouseHandler getMouseHandler() {
		return super.getMouseHandler();
	}

	@Override
	protected String getBackgroundStyle() {
		return StyleSettings.TAG_BUTTON_BACKGROUND;
	}

	@Override
	protected void drawInternal(Screen screen) {
		Rectangle rect = getInnerRect();
		Writer writer = screen.writerBuilder().layer(getLayer()).build();
		if (text != null) {
			writer.border(rect.x(), rect.y(), rect.width(), rect.height());
			writer.text(text, rect, HorizontalAlign.CENTER, VerticalAlign.CENTER);
		}

		super.drawInternal(screen);
	}

	public @Nullable Dimension getPreferredDimension() {
		return null;
	}

	public void setText(String text) {
		this.text = text;
	}

	public void setAction(Runnable action) {
		this.action = action;
	}

	private void keySelect() {
		dispatch();
	}

	private void mouseSelect(MouseEvent event) {
		dispatch();
	}

	private void dispatch() {
		dispatch(ShellMessageBuilder.ofView(this, ButtonViewSelectEvent.of(this)));
		if (action != null) {
			dispatchRunnable(action);
		}
	}

	public record ButtonViewItemEventArgs() implements ViewEventArgs {

		public static ButtonViewItemEventArgs of() {
			return new ButtonViewItemEventArgs();
		}
	}

	public record ButtonViewSelectEvent(View view, ButtonViewItemEventArgs args) implements ViewEvent {

		public static ButtonViewSelectEvent of(View view) {
			return new ButtonViewSelectEvent(view, ButtonViewItemEventArgs.of());
		}
	}

}
