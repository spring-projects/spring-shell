/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component;

import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.assertj.core.api.AbstractAssert;

/**
 * Custom assertj assertions.
 *
 * @author Janne Valkealahti
 */
public class ShellAssertions {

	public static StringOrderAssert assertStringOrderThat(String actual) {
		return new StringOrderAssert(actual);
	}

	public static class StringOrderAssert extends AbstractAssert<StringOrderAssert, String> {

		protected StringOrderAssert(String out) {
			super(out, StringOrderAssert.class);
		}

		public StringOrderAssert containsInOrder(String... expected) {
			isNotNull();
			int[] indexes = new int[expected.length];
			for (int i = 0; i < expected.length; i++) {
				indexes[i] = actual.indexOf(expected[i]);
			}
			for (int i = 0; i < expected.length; i++) {
				if (indexes[i] < 0) {
					failWithMessage("Item [%s] not found from output [%s]", expected[i], actual);
				}
			}
			if (!isSorted(indexes)) {
				String expectedStr = Stream.of(expected).collect(Collectors.joining(","));
				String indexStr = IntStream.of(indexes)
					.mapToObj(i -> ((Integer) i).toString())
					.collect(Collectors.joining(","));
				failWithMessage("Items [%s] are in wrong order, indexes are [%s], output is [%s]", expectedStr,
						indexStr, actual);
			}
			return this;
		}

		private boolean isSorted(int[] array) {
			for (int i = 0; i < array.length - 1; i++) {
				if (array[i] > array[i + 1])
					return false;
			}
			return true;
		}

	}

}
