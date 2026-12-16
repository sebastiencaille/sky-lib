package ch.scaille.example.gui.controller;

import ch.scaille.testing.testpilot.swing.page.ByName;
import ch.scaille.testing.testpilot.swing.JLabelAssertionBuilder;
import ch.scaille.testing.testpilot.swing.JListAssertionBuilder;
import ch.scaille.testing.testpilot.swing.JTableAssertionBuilder;
import ch.scaille.testing.testpilot.swing.JTextFieldAssertionBuilder;
import ch.scaille.testing.testpilot.swing.JToggleButtonAssertionBuilder;

public interface ControllerExamplePageComponents {

    @ByName("booleanEditor")
    JToggleButtonAssertionBuilder booleanEditor();

    @ByName("booleanEditorCheck")
    JLabelAssertionBuilder booleanEditorCheck();

    @ByName("intStringEditor")
    JTextFieldAssertionBuilder intStringEditor();

    @ByName("intCheck")
    JLabelAssertionBuilder intCheck();

    @ByName("dynamicListEditor")
    JListAssertionBuilder dynamicListEditor();

    @ByName("dynamicListSelectionCheck")
    JLabelAssertionBuilder dynamicListSelectionCheck();

    @ByName("staticListEditor")
    JListAssertionBuilder staticListEditor();

    @ByName("staticListSelectionCheck")
    JLabelAssertionBuilder staticListSelectionCheck();

    @ByName("tableSelectionEditor")
    JTableAssertionBuilder tableSelectionEditor();

    @ByName("tableSelectionCheck")
    JLabelAssertionBuilder tableSelectionCheck();

}
