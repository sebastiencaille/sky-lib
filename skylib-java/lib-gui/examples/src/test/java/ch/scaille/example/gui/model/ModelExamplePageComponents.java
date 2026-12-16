package ch.scaille.example.gui.model;

import ch.scaille.testing.testpilot.swing.page.ByName;
import ch.scaille.testing.testpilot.swing.JTableAssertionBuilder;
import ch.scaille.testing.testpilot.swing.JToggleButtonAssertionBuilder;

public interface ModelExamplePageComponents {

	@ByName("reverseOrder")
	JToggleButtonAssertionBuilder reverseOrder();

	@ByName("enableFilter")
	JToggleButtonAssertionBuilder enableFilter();

	@ByName("listTable")
	JTableAssertionBuilder listTable();

}
