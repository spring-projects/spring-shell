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
 * Annotation marking a method parameter as an option to a {@link Command}.
 *
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.PARAMETER)
@Documented
public @interface Option {

	/**
	 * Short name of an option.
	 * @return Option short name, defaults to empty.
	 */
	char shortName() default ' ';

	/**
	 * Long name of an option.
	 * @return Option long name, defaults to empty.
	 */
	String longName() default "";

	/**
	 * Return a short description of the option.
	 * @return description of the option
	 */
	String description() default "";

	/**
	 * Mark option required.
	 * @return true if option is required, defaults to false.
	 */
	boolean required() default false;

	/**
	 * Define option default value.
	 * @return default value
	 */
	String defaultValue() default "";

}
