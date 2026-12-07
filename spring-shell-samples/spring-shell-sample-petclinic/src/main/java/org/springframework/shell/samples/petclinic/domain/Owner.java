/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.samples.petclinic.domain;

/**
 * @author Mahmoud Ben Hassine
 */
public record Owner(int id, String firstName, String lastName) {
}