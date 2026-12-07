/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test for BeanListTableModel.
 *
 * @author Eric Bottard
 */
class BeanListTableModelTest extends AbstractTestWithSample {

	@Test
	void testSimpleConstructor() throws IOException {

		List<Person> data = data();

		Table table = new TableBuilder(new BeanListTableModel<>(Person.class, data)).build();
		String result = table.render(80);
		assertThat(result).isEqualTo(sample());
	}

	@Test
	void testExplicitPropertyNames() throws IOException {

		List<Person> data = data();

		Table table = new TableBuilder(new BeanListTableModel<>(data, "lastName", "firstName")).build();
		String result = table.render(80);
		assertThat(result).isEqualTo(sample());
	}

	@Test
	void testHeaderRow() throws IOException {

		List<Person> data = data();

		LinkedHashMap<String, Object> header = new LinkedHashMap<>();
		header.put("lastName", "Last Name");
		header.put("firstName", "First Name");

		Table table = new TableBuilder(new BeanListTableModel<>(data, header)).build();
		String result = table.render(80);
		assertThat(result).isEqualTo(sample());
	}

	private List<Person> data() {
		List<Person> data = new ArrayList<>();
		data.add(new Person("Alice", "Clark", 12));
		data.add(new Person("Bob", "Smith", 42));
		data.add(new Person("Sarah", "Connor", 38));
		return data;
	}

	public static class Person {

		private int age;

		private String firstName;

		private String lastName;

		public Person(String firstName, String lastName, int age) {
			this.age = age;
			this.firstName = firstName;
			this.lastName = lastName;
		}

		public int getAge() {
			return age;
		}

		public String getFirstName() {
			return firstName;
		}

		public String getLastName() {
			return lastName;
		}

	}

}
