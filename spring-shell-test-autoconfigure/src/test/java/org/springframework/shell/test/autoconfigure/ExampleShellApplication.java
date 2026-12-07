/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.test.autoconfigure;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.shell.core.command.annotation.Command;

/**
 * Example {@link SpringBootApplication @SpringBootApplication} for use with
 * {@link ShellTest @ShellTest} tests.
 *
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 */
@SpringBootApplication
public class ExampleShellApplication {

	@Command(name = "hi", description = "Says hello")
	public String hello() {
		return "hello";
	}

}
