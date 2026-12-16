import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.lib.generator.utils {
	exports ch.scaille.generators.util;
    requires transitive ch.scaille.lib.utils;
}