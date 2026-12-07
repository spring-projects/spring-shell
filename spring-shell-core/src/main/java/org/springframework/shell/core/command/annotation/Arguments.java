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
 * Annotation marking a method parameter as a target for a collection of arguments to a
 * {@link Command}. The parameter type must be an array or a collection.
 *
 * @author Mahmoud Ben Hassine
 * @author David Pilar
 * @since 4.0.0
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.PARAMETER)
@Documented
public @interface Arguments {

	/**
	 * Define the maximum number of arguments to be collected. By default, all remaining
	 * arguments are collected.
	 * @return the maximum number of arguments to be collected
	 * @since 4.0.2
	 */
	int arity() default Integer.MAX_VALUE;

	/**
	 * Return a description of the arguments.
	 * @return description of the arguments
	 * @since 4.0.4
	 */
	String description() default "";

}
