/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command.availability;

import org.jspecify.annotations.Nullable;
import org.springframework.util.Assert;

/**
 * Indicates whether a command is currently available or not. When not available, provides
 * a reason.
 *
 * @author Eric Bottard
 * @author Piotr Olaszewski
 * @author Mahmoud Ben Hassine
 */
public record Availability(@Nullable String reason) {

	public static Availability available() {
		return new Availability(null);
	}

	public static Availability unavailable(String reason) {
		Assert.notNull(reason, "Reason for not being available must be provided");
		return new Availability(reason);
	}

	public boolean isAvailable() {
		return reason == null;
	}

}
