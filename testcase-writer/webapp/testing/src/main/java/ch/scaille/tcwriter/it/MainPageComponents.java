package ch.scaille.tcwriter.it;

import ch.scaille.testing.testpilot.selenium.page.Find;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public interface MainPageComponents {

    @Find(@FindBy(id = "dictionarySelector"))
    WebElement dictionarySelector();

    @Find(@FindBy(id = "dictionarySelect"))
    WebElement dictionarySelect();

    @Find(@FindBy(id = "testcaseSelector"))
    WebElement testCaseSelector();

    @Find(@FindBy(id = "testcaseSelect"))
    WebElement testCaseSelect();

    @Find(@FindBy(id = "executeTc"))
    WebElement executeTc();
}
