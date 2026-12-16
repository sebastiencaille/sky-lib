import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.lib.testing.selenium.test.page {
    exports ch.scaille.tcwriter.pilot.selenium;
    opens ch.scaille.tcwriter.pilot.selenium;
    requires transitive ch.scaille.lib.testing.gui.pilot.selenium;
    requires undertow.core;
}