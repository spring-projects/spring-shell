/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.message;

import java.util.UUID;

import org.jspecify.annotations.Nullable;
import reactor.util.context.Context;
import reactor.util.context.ContextView;

import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.shell.jline.tui.component.view.control.View;
import org.springframework.shell.jline.tui.component.view.event.EventLoop;

/**
 * Lightweight type-safe header accessor avoiding object creation just to access a header.
 *
 * @author Janne Valkealahti
 * @author Piotr Olaszewski
 * @see ShellMessageHeaderAccessor
 */
public final class StaticShellMessageHeaderAccessor {

	private StaticShellMessageHeaderAccessor() {
	}

	public static @Nullable UUID getId(Message<?> message) {
		Object value = message.getHeaders().get(MessageHeaders.ID);
		if (value == null) {
			return null;
		}
		return (value instanceof UUID ? (UUID) value : UUID.fromString(value.toString()));
	}

	public static @Nullable Long getTimestamp(Message<?> message) {
		Object value = message.getHeaders().get(MessageHeaders.TIMESTAMP);
		if (value == null) {
			return null;
		}
		return (value instanceof Long ? (Long) value : Long.parseLong(value.toString()));
	}

	public static @Nullable Integer getPriority(Message<?> message) {
		Number priority = message.getHeaders().get(ShellMessageHeaderAccessor.PRIORITY, Number.class);
		return (priority != null ? priority.intValue() : null);
	}

	public static @Nullable View getView(Message<?> message) {
		View view = message.getHeaders().get(ShellMessageHeaderAccessor.VIEW, View.class);
		return view;
	}

	/**
	 * Get a {@link ContextView} header if present.
	 * @param message the message to get a header from.
	 * @return the {@link ContextView} header if present.
	 */
	public static ContextView getReactorContext(Message<?> message) {
		ContextView reactorContext = message.getHeaders()
			.get(ShellMessageHeaderAccessor.REACTOR_CONTEXT, ContextView.class);
		if (reactorContext == null) {
			reactorContext = Context.empty();
		}
		return reactorContext;
	}

	/**
	 * Get a {@link EventLoop.Type} header if present.
	 * @param message the message to get a header from.
	 * @return the {@link EventLoop.Type} header if present.
	 */
	public static EventLoop.@Nullable Type getEventType(Message<?> message) {
		return message.getHeaders().get(ShellMessageHeaderAccessor.EVENT_TYPE, EventLoop.Type.class);
	}

}
