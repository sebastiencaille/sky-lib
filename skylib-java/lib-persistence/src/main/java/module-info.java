import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.lib.persistence {
    exports ch.scaille.util.persistence.handlers;
    exports ch.scaille.util.persistence;
    requires ch.scaille.lib.utils;
}