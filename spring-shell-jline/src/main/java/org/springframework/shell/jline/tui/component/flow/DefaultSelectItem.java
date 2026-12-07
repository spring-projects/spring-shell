/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.flow;

/**
 * Default impl for {@link SelectItem}.
 *
 * @author Janne Valkealahti
 */
public class DefaultSelectItem implements SelectItem {

	private String name;

	private String item;

	private boolean enabled;

	private boolean selected;

	public DefaultSelectItem(String name, String item, boolean enabled, boolean selected) {
		this.name = name;
		this.item = item;
		this.enabled = enabled;
		this.selected = selected;
	}

	@Override
	public String name() {
		return name;
	}

	@Override
	public String item() {
		return item;
	}

	@Override
	public boolean enabled() {
		return enabled;
	}

	@Override
	public boolean selected() {
		return selected;
	}

}