/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

import org.jspecify.annotations.Nullable;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.shell.jline.tui.component.ViewComponent.ViewComponentRun;

/**
 * Executor for {@code ViewComponent}. Purpose of this executor is to run component in a
 * thread so that it doesn't need to block from a command.
 *
 * @author Janne Valkealahti
 * @author Piotr Olaszewski
 */
public class ViewComponentExecutor implements AutoCloseable {

	private final Log log = LogFactory.getLog(ViewComponentExecutor.class);

	private final SimpleAsyncTaskExecutor executor;

	private @Nullable Future<?> future;

	public ViewComponentExecutor() {
		this.executor = new SimpleAsyncTaskExecutor();
	}

	@Override
	public void close() throws Exception {
		this.executor.close();
	}

	private static class FutureViewComponentRun implements ViewComponentRun {

		private Future<?> future;

		private FutureViewComponentRun(Future<?> future) {
			this.future = future;
		}

		@Override
		public void await() {
			try {
				this.future.get();
			}
			catch (InterruptedException e) {
			}
			catch (ExecutionException e) {
			}
		}

		@Override
		public void cancel() {
			this.future.cancel(true);
		}

		@Override
		public boolean isDone() {
			return this.future.isDone();
		}

	}

	/**
	 * Execute runnable and return state which can be used for further operations.
	 * @param runnable the runnable
	 * @return run state
	 */
	public ViewComponentRun start(Runnable runnable) {
		if (future != null && !future.isDone()) {
			throw new IllegalStateException("Can run component as there is existing one in non stopped state");
		}
		future = executor.submit(() -> {
			log.debug("About to run component");
			runnable.run();
			log.debug("Finished run component");
		});
		return new FutureViewComponentRun(future);
	}

	/**
	 * Stop a {@code ViewComponent} which has been previously started with this executor.
	 */
	public void stop() {
		if (future != null) {
			future.cancel(true);
		}
		future = null;
	}

}
