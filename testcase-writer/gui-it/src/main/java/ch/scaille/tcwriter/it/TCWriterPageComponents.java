package ch.scaille.tcwriter.it;

import ch.scaille.testing.testpilot.swing.page.ByName;
import ch.scaille.testing.testpilot.swing.JButtonAssertionBuilder;
import ch.scaille.testing.testpilot.swing.JListAssertionBuilder;
import ch.scaille.testing.testpilot.swing.JTableAssertionBuilder;

public interface TCWriterPageComponents {

	@ByName("Actors")
	JListAssertionBuilder actors();

	@ByName("Actions")
	JListAssertionBuilder actions();

	@ByName("Selectors")
	JListAssertionBuilder selectors();

	@ByName("selector-valueTable")
	JTableAssertionBuilder selectorValue();

	@ByName("Parameters0")
	JListAssertionBuilder parameters0();

	@ByName("param0-valueTable")
	JTableAssertionBuilder parameters0Value();

	@ByName("StepsTable")
	JTableAssertionBuilder stepsTable();

	@ByName("AddStep")
	JButtonAssertionBuilder addStep();

	@ByName("ApplyStep")
	JButtonAssertionBuilder applyStep();

	@ByName("NewTC")
	JButtonAssertionBuilder newTC();

	@ByName("LoadTC")
	JButtonAssertionBuilder loadTC();

	@ByName("SaveTC")
	JButtonAssertionBuilder saveTC();

}
