package ch.scaille.tcwriter.it;

import java.util.function.Consumer;
import java.util.function.Function;
import ch.scaille.testing.testpilot.selenium.page.PagePilot;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import ch.scaille.testing.testpilot.selenium.SeleniumPilot;
import ch.scaille.util.helpers.LambdaExt;

public class MainPage extends PagePilot<MainPageComponents> {


	public MainPage(SeleniumPilot pilot) {
		super(pilot, MainPageComponents.class);
	}

    /**
	 * To select the application context
	 * 
	 * @param selector          the context selector (drop down)
	 * @param selectorSelection the selection on the selector
	 * @param button            the button that applies the selection
	 */
	public record ContextSelector(Function<MainPageComponents, WebElement> selector, Consumer<WebElement> selectorSelection, Function<MainPageComponents, WebElement> button) {
	}

	public static ContextSelector dictionary(String name) {
		return new ContextSelector(
				MainPageComponents::dictionarySelector,
				e -> new Select(e).selectByVisibleText(name),
				MainPageComponents::dictionarySelect);
	}

	public static ContextSelector testDictionary() {
		return dictionary("Test dictionary");
	}
	
	public static ContextSelector currentTestCase() {
		return new ContextSelector(MainPageComponents::testCaseSelector, LambdaExt::emptyC, MainPageComponents::testCaseSelect);
	}

	public void select(ContextSelector contextSelector) {
		on(find(contextSelector.selector)).failUnless().applied(selectorComponent -> {
			contextSelector.selectorSelection.accept(selectorComponent);
			get(contextSelector.button).click();
		});
	}

	public void assertAvailable(ContextSelector contextSelector) {
		on(find(contextSelector.selector))
			.failUnless()
			.asserted(element -> Assertions.assertNotEquals("", element.getText(),  element + " has no selectable entry"));
	}

	public void executeTC() {
		on(page::executeTc).failUnless().applied(WebElement::click);
	}
}
