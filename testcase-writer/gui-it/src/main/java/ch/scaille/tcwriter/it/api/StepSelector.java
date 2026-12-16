package ch.scaille.tcwriter.it.api;

import static ch.scaille.testing.testpilot.factories.Reporting.checkingThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.function.Consumer;

import ch.scaille.tcwriter.annotations.TCApi;
import ch.scaille.tcwriter.it.TCWriterPageComponents;

@TCApi(description = "Step selector", humanReadable = "Step selector", isSelector = true)
public interface StepSelector extends Consumer<TCWriterPageComponents> {

	@TCApi(description = "Step at index", humanReadable = "select the step %s")
	static StepSelector selectStep(@TCApi(description = "index", humanReadable = "at row") final int ordinal) {
		return page -> {
			final int tableIndex = ordinal - 1;
			final var stepsTable = page.stepsTable();
			stepsTable.failWith(checkingThat("the step " + ordinal + " exists"))
					.unless()
					.asserted(component -> assertTrue(tableIndex < component.getRowCount(), "Step must exist"));
			stepsTable.failUnless().selectRow(tableIndex);
		};

	}

	@TCApi(description = "Append a step to the test", humanReadable = "add a step to the test case")
	static StepSelector addStep() {
		return page -> {
			final var stepsTable = page.stepsTable();
			stepsTable.failWith("selecting the last step").unless().appliedCtxt(pc -> {
				final var table = pc.component();
				final int stepsCount = table.getRowCount();
				if (stepsCount > 0) {
					table.setRowSelectionInterval(stepsCount - 1, stepsCount - 1);
				}
			});
			page.addStep().failUnless().click();
		};

	}

	@TCApi(description = "Selected step", humanReadable = "")
	static StepSelector currentStep() {
		return page -> page.stepsTable().failWith(checkingThat("a step is selected"))
				.unless()
				.asserted(component -> assertTrue(component.getSelectedRowCount() > 0));
	}

}
