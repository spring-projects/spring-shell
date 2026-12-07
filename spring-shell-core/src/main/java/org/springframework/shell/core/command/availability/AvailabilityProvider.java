/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command.availability;

import java.util.function.Supplier;

/**
 * Interface resolving {@link Availability}.
 *
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 */
@FunctionalInterface
public interface AvailabilityProvider extends Supplier<Availability> {

	static AvailabilityProvider alwaysAvailable() {
		return of(Availability.available());
	}

	static AvailabilityProvider of(Availability availability) {
		return () -> availability;
	}

}
