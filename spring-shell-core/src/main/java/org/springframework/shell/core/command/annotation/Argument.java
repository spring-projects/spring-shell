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

/**
 * Annotation marking a method parameter as an argument to a {@link Command}.
 *
 * @author Mahmoud Ben Hassine
 * @since 4.0.0
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.PARAMETER)
@Documented
public @interface Argument {

	/**
	 * Index of the argument
	 * @return the index of the argument
	 */
	int index();

	/**
	 * Return a description of the argument.
	 * @return description of the argument
	 */
	String description() default "";

	/**
	 * Define argument's default value.
	 * @return default value
	 */
	String defaultValue() default "";

}
