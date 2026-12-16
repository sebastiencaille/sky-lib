import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.lib.testing.gui.pilot.swing {
	
	exports ch.scaille.testing.testpilot.swing;
    exports ch.scaille.testing.testpilot.swing.page;

    requires ch.scaille.lib.utils;
    requires transitive ch.scaille.lib.gui.pilot.core;
    requires transitive java.desktop;
    requires transitive org.assertj.core;
}