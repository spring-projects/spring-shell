/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.config;

import java.nio.file.Path;

/**
 * Interface providing a {@link Path} to a location where user level runtime configuration
 * files are strored.
 *
 * @author Janne Valkealahti
 */
@FunctionalInterface
public interface UserConfigPathProvider {

	/**
	 * Provides a path to a user config location.
	 * @return a path to user config location
	 */
	Path provide();

}
