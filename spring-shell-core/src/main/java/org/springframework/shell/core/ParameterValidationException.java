/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core;

import java.util.Set;

import jakarta.validation.ConstraintViolation;

/**
 * Thrown when one or more parameters fail bean validation constraints.
 *
 * @author Eric Bottard
 * @author Janne Valkealahti
 */
public class ParameterValidationException extends RuntimeException {

	private final Set<ConstraintViolation<Object>> constraintViolations;

	public ParameterValidationException(Set<ConstraintViolation<Object>> constraintViolations) {
		this.constraintViolations = constraintViolations;
	}

	public Set<ConstraintViolation<Object>> getConstraintViolations() {
		return constraintViolations;
	}

}
