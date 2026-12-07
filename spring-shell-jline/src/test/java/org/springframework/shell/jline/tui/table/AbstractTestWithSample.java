/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;

import org.springframework.util.Assert;
import org.springframework.util.FileCopyUtils;

/**
 * Base class that allows reading a sample result rendering of a table, based on the
 * actual class and method name of the test.
 *
 * @author Eric Bottard
 */
class AbstractTestWithSample {

	private String testName;

	@BeforeEach
	void setup(TestInfo testInfo) {
		testName = testInfo.getDisplayName().replace("()", "");
	}

	protected String sample() throws IOException {
		String sampleName = String.format("%s-%s.txt", this.getClass().getSimpleName(), testName);
		InputStream stream = TableTest.class.getResourceAsStream(sampleName);
		Assert.notNull(stream, "Can't find expected rendering result at " + sampleName);
		return FileCopyUtils.copyToString(new InputStreamReader(stream, StandardCharsets.UTF_8)).replace("&", "");
	}

	/**
	 * Generate a simple rows x columns model made of chars.
	 */
	protected TableModel generate(int rows, int columns) {
		Character[][] data = new Character[rows][columns];
		for (int row = 0; row < rows; row++) {
			data[row] = new Character[columns];
			for (int column = 0; column < columns; column++) {
				data[row][column] = (char) ('a' + row * columns + column);
			}
		}
		return new ArrayTableModel(data);
	}

}
