/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core;

/**
 * Interface for shell runners.
 *
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 */
public interface ShellRunner {

	/**
	 * Execute {@code ShellRunner} with given args.
	 * @param args the raw arguments
	 * @throws Exception possible error during run
	 */
	void run(String[] args) throws Exception;

}
