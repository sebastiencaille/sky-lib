package ch.scaille.testing.testpilot.selenium.page;

import ch.scaille.testing.testpilot.ComponentProxy;
import ch.scaille.testing.testpilot.selenium.SeleniumAssertionBuilder;
import ch.scaille.testing.testpilot.selenium.SeleniumPilot;
import ch.scaille.testing.testpilot.selenium.WebElementPilot;
import lombok.Getter;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Allows to pilot application using an interface that provides WebElements.
 * <br>
 * Examples, for PageComponents page with <code>@Find(@FindBy(id = "myComponent")) WebElement myComponent()</code>:
 * <ul>
 *     <li><code>on(find(page::myComponents)). ...</code></li>
 *     <li><code>get(page::myComponents).click() ...</code></li>
 * </ul>
 *
 * @param <T> the type of the Page Components interfaces
 */

public class PagePilot<T> {

	@Getter
    protected final SeleniumPilot pilot;

	public WebDriver getDriver() {
		return pilot.getDriver();
	}

	protected final T page;

	public PagePilot(SeleniumPilot pilot, Class<T> componentProvider) {
		this.pilot = pilot;
		this.page = ComponentProxy.forPage(componentProvider, Find.class,
				(ann, name, _, _) -> getDriver().findElement(new ObjectAnnotations(name, ann.value(), ann.all(), ann.bys()).buildBy()));
	}

	public Supplier<WebElement> find(Function<T, WebElement> extractor) {
		return () -> extractor.apply(page);
	}

	public WebElement get(Function<T, WebElement> extractor) {
		return extractor.apply(page);
	}

	public SeleniumAssertionBuilder on(Supplier<@Nullable WebElement> element) {
		return new SeleniumAssertionBuilder(pilotOf(_ -> element.get()));
	}

	public SeleniumAssertionBuilder on(By by) {
		return new SeleniumAssertionBuilder(pilotOf(driver -> driver.findElement(by)));
	}

	/**
	 * Creates a pilot to interact with a WebElement
	 */
	protected WebElementPilot pilotOf(Supplier<WebElement> element) {
		return new WebElementPilot(pilot) {
			@Override
			protected Optional<WebElement> loadGuiComponent() {
				return Optional.ofNullable(element.get());
			}

			@Override
			protected Optional<String> getDescription() {
				return super.getDescription().or(() -> Optional.ofNullable(element.get()).map(Object::toString));
			}

			@Override
			public String toString() {
				return "Element of page " + getClass();
			}
		};
	}
	
	public SeleniumAssertionBuilder on(ExpectedCondition<WebElement> conditions) {
		return new SeleniumAssertionBuilder(pilotOf(conditions));
	}
	
	/**
	 * Creates a pilot to interact with a WebElement
	 */
	protected WebElementPilot pilotOf(ExpectedCondition<@Nullable WebElement> conditions) {
		return new WebElementPilot(pilot) {
			@Override
			protected Optional<WebElement> loadGuiComponent() {

				return Optional.ofNullable(conditions.apply(pilot.getDriver()));
			}

			@Override
			protected Optional<String> getDescription() {
				return super.getDescription().or(() -> Optional.of(conditions.toString()));
			}

			@Override
			public String toString() {
				return "Element of page " + getClass();
			}
		};
	}

}
