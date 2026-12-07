/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import org.jspecify.annotations.Nullable;

import java.util.Map;

/**
 * A formatter suited for key-value pairs, that renders each mapping on a new line.
 *
 * @author Eric Bottard
 * @author Piotr Olaszewski
 */
public class MapFormatter implements Formatter {

	private final String separator;

	public MapFormatter(String separator) {
		this.separator = separator;
	}

	@Override
	public String[] format(@Nullable Object value) {
		if (value == null) {
			return new String[] { "" };
		}
		Map<?, ?> map = (Map<?, ?>) value;
		String[] result = new String[map.size()];
		int i = 0;
		for (Map.Entry<?, ?> kv : map.entrySet()) {
			result[i++] = kv.getKey() + separator + kv.getValue();
		}
		return result;
	}

}
