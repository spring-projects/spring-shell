/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.springframework.context.annotation.Import;
import org.springframework.shell.core.command.annotation.support.EnableCommandRegistrar;
import org.springframework.stereotype.Component;

/**
 * Enable support for {@link Command @Command} annotated classes. {@code @Command} classes
 * can be registered directly on this annotation.
 *
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(EnableCommandRegistrar.class)
@Component
public @interface EnableCommand {

	/**
	 * Defines candidate classes for shell commands.
	 * @return candidate classes for shell commands
	 */
	Class<?>[] value() default {};

}
