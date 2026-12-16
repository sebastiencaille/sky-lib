package ch.scaille.tcwriter.pilot.selenium;

import ch.scaille.testing.testpilot.selenium.page.Find;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public interface ExamplePageElements {

    @Find(@FindBy(xpath = "//div[@id='TextChange']"))
    WebElement textChange();

}
