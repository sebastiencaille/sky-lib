package ch.scaille.tcwriter.it.api;

import java.util.function.Function;

import ch.scaille.tcwriter.annotations.TCApi;
import ch.scaille.tcwriter.it.TCWriterPageComponents;
import ch.scaille.testing.testpilot.swing.JTableAssertionBuilder;

@TCApi(description = "Action parameter selection", humanReadable = "Action parameter selection", isSelector = true)
public interface ParameterSelector extends Function<TCWriterPageComponents, JTableAssertionBuilder> {

	@TCApi(description = "Current selector", humanReadable = "|the selector")
    static ParameterSelector currentSelector() {
		return TCWriterPageComponents::selectorValue;
	}

	@TCApi(description = "Current parameter", humanReadable = "|the parameter")
    static ParameterSelector parameter() {
		return TCWriterPageComponents::parameters0Value;
	}

}
