import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.lib.gui.validation {
    exports ch.scaille.gui.validation;
    requires ch.scaille.lib.utils;
    requires ch.scaille.lib.javabeans;
    requires transitive ch.scaille.lib.gui;
    requires transitive jakarta.validation;
    requires transitive jakarta.el;
}