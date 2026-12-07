/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.event.processor;

import java.time.Duration;

import reactor.core.publisher.Flux;

import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.shell.jline.tui.component.message.ShellMessageHeaderAccessor;
import org.springframework.shell.jline.tui.component.message.StaticShellMessageHeaderAccessor;
import org.springframework.shell.jline.tui.component.view.event.EventLoop;
import org.springframework.shell.jline.tui.component.view.event.EventLoop.EventLoopProcessor;

/**
 * {@link EventLoopProcessor} converting incoming message into animation tick messages.
 *
 * @author Janne Valkealahti
 */
public class AnimationEventLoopProcessor implements EventLoopProcessor {

	@Override
	public boolean canProcess(Message<?> message) {
		if (EventLoop.Type.SYSTEM.equals(StaticShellMessageHeaderAccessor.getEventType(message))) {
			if (message.getHeaders().containsKey("animationstart")) {
				return true;
			}
		}
		return false;
	}

	@Override
	public Flux<? extends Message<?>> process(Message<?> message) {
		return Flux.range(0, 40).delayElements(Duration.ofMillis(100)).map(i -> {
			return MessageBuilder.withPayload(i)
				.setHeader(ShellMessageHeaderAccessor.EVENT_TYPE, EventLoop.Type.SYSTEM)
				.setHeader("animationtick", true)
				.setHeader("animationfrom", 0)
				.setHeader("animationto", 9)
				.build();
		});
	}

}
