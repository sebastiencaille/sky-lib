package ch.scaille.testing.testpilot.selenium.page;

import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Find {

    String UNSET_FIND_BY = "__UnsetFindBy__";

    FindBy value() default @FindBy(id = UNSET_FIND_BY);
    FindAll all() default @FindAll({});
    FindBys bys() default @FindBys({});
}
