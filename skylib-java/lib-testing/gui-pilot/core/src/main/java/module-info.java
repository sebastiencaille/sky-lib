import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.lib.gui.pilot.core {
    exports ch.scaille.testing.testpilot;
    exports ch.scaille.testing.testpilot.factories;
    
    exports ch.scaille.testing.testpilot.jupiter;
    opens ch.scaille.testing.testpilot;
    
    exports ch.scaille.testing.testpilot.builder;
    opens ch.scaille.testing.testpilot.builder;

    requires transitive org.junit.jupiter.api;
    requires transitive ch.scaille.lib.utils;

    requires java.desktop;
    requires org.assertj.core;
}