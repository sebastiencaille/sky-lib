package ch.scaille.tcwriter.it.api;

import java.util.function.BiConsumer;
import java.util.function.Function;

import ch.scaille.tcwriter.annotations.TCApi;
import ch.scaille.tcwriter.it.TCGuiPilot;
import ch.scaille.tcwriter.it.TCWriterPageComponents;
import ch.scaille.testing.testpilot.swing.JButtonAssertionBuilder;
import ch.scaille.testing.testpilot.swing.JFileDialogPilot;
import org.jspecify.annotations.Nullable;

@TCApi(description = "Main frame actions", humanReadable = "Main frame actions")
public class MainFrameAction {

	private final Function<TCWriterPageComponents, JButtonAssertionBuilder> button;
	@Nullable
	private final BiConsumer<TCGuiPilot, Runnable> dialogHandler;

	public MainFrameAction(final Function<TCWriterPageComponents, JButtonAssertionBuilder> button,
	                       @Nullable BiConsumer<TCGuiPilot, Runnable> dialogHandler) {
		this.button = button;
		this.dialogHandler = dialogHandler;
	}

	public void execute(TCWriterPageComponents page, final TCGuiPilot guiPilot) {
		Runnable buttonClick = () -> button.apply(page).failUnless().click();
		if (dialogHandler != null) {
			dialogHandler.accept(guiPilot, buttonClick);
		} else {
			buttonClick.run();
		}
	}

	@TCApi(description = "Load a test case", humanReadable = "load the test \"%s\"")
	public static MainFrameAction loadTC(final String testName) {
		return new MainFrameAction(TCWriterPageComponents::loadTC, (g, r) -> JFileDialogPilot.openFile(g).execute(r, testName));
	}

	@TCApi(description = "Save a test case", humanReadable = "save the test \"%s\"")
	public static MainFrameAction saveTC(final String testName) {
		return new MainFrameAction(TCWriterPageComponents::saveTC, (g, r) -> JFileDialogPilot.saveFile(g).execute(r, testName));
	}

	@TCApi(description = "Create a test case", humanReadable = "create a new test")
	public static MainFrameAction newTC() {
		return new MainFrameAction(TCWriterPageComponents::newTC, null);
	}

}
