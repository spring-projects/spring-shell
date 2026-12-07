/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.samples.petclinic;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabase;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;
import org.springframework.shell.core.ShellRunner;
import org.springframework.shell.core.command.annotation.EnableCommand;
import org.springframework.shell.jline.DefaultJLineShellConfiguration;
import org.springframework.shell.samples.petclinic.commands.*;

/**
 * @author Mahmoud Ben Hassine
 */
@EnableCommand({ SpringShellApplication.class, PetCommands.class })
@Import(DefaultJLineShellConfiguration.class)
public class SpringShellApplication {

	public static void main(String[] args) throws Exception {
		Class<?>[] classes = { SpringShellApplication.class, PetCommands.class };
		ApplicationContext context = new AnnotationConfigApplicationContext(classes);
		ShellRunner runner = context.getBean(ShellRunner.class);
		runner.run(args);
	}

	@Bean
	public OwnersListCommand ownersCommand(JdbcClient jdbcClient) {
		return new OwnersListCommand(jdbcClient);
	}

	@Bean
	public OwnerDetailsCommand ownerDetailsCommand(JdbcClient jdbcClient) {
		return new OwnerDetailsCommand(jdbcClient);
	}

	@Bean
	public VetsListCommand vetsCommand(JdbcClient jdbcClient) {
		return new VetsListCommand(jdbcClient);
	}

	@Bean
	public VetDetailsCommand vetDetailsCommand(JdbcClient jdbcClient) {
		return new VetDetailsCommand(jdbcClient);
	}

	@Bean
	public JdbcClient jdbcClient() {
		EmbeddedDatabase database = new EmbeddedDatabaseBuilder().setType(EmbeddedDatabaseType.H2)
			.addScript("schema.sql")
			.addScript("data.sql")
			.build();
		return JdbcClient.create(database);
	}

}