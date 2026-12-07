/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command.exit;

import java.util.function.Function;

import org.springframework.shell.core.command.ExitStatus;

/**
 * Interface to map exceptions to {@link ExitStatus}. Typically, providing exception
 * implementing boot's {@code ExitCodeGenerator}.
 *
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 */
public interface ExitStatusExceptionMapper extends Function<Exception, ExitStatus> {

}
