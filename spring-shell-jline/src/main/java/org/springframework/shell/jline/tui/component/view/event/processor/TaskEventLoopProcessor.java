/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.event.processor;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.shell.jline.tui.component.message.StaticShellMessageHeaderAccessor;
import org.springframework.shell.jline.tui.component.view.event.EventLoop;
import org.springframework.shell.jline.tui.component.view.event.KeyBindingConsumerArgs;
import org.springframework.shell.jline.tui.component.view.event.EventLoop.EventLoopProcessor;
import org.springframework.shell.jline.tui.component.view.event.MouseBindingConsumerArgs;

public class TaskEventLoopProcessor implements EventLoopProcessor {

	@Override
	public boolean canProcess(Message<?> message) {
		if (EventLoop.Type.TASK.equals(StaticShellMessageHeaderAccessor.getEventType(message))) {
			Object payload = message.getPayload();
			if (payload instanceof Runnable) {
				return true;
			}
			else if (payload instanceof KeyBindingConsumerArgs) {
				return true;
			}
			else if (payload instanceof MouseBindingConsumerArgs) {
				return true;
			}
		}
		return false;
	}

	@Override
	public Flux<? extends Message<?>> process(Message<?> message) {
		Object payload = message.getPayload();
		if (payload instanceof Runnable) {
			return processRunnable(message);
		}
		else if (payload instanceof KeyBindingConsumerArgs) {
			return processKeyConsumer(message);
		}
		else if (payload instanceof MouseBindingConsumerArgs) {
			return processMouseConsumer(message);
		}
		// should not happen
		throw new IllegalArgumentException();
	}

	private Flux<? extends Message<?>> processRunnable(Message<?> message) {
		return Mono.just(message.getPayload())
			.ofType(Runnable.class)
			.flatMap(Mono::fromRunnable)
			.then(Mono.just(MessageBuilder.withPayload(new Object()).build()))
			.flux();
	}

	private Flux<? extends Message<?>> processMouseConsumer(Message<?> message) {
		return Mono.just(message.getPayload())
			.ofType(MouseBindingConsumerArgs.class)
			.flatMap(args -> Mono.fromRunnable(() -> {
				args.consumer().accept(args.event());
			}))
			.then(Mono.just(MessageBuilder.withPayload(new Object()).build()))
			.flux();
	}

	private Flux<? extends Message<?>> processKeyConsumer(Message<?> message) {
		return Mono.just(message.getPayload())
			.ofType(KeyBindingConsumerArgs.class)
			.flatMap(args -> Mono.fromRunnable(() -> {
				args.consumer().accept(args.event());
			}))
			.then(Mono.just(MessageBuilder.withPayload(new Object()).build()))
			.flux();
	}

}
