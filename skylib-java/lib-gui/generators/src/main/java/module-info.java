import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.lib.gui.generators {

	exports ch.scaille.gui.mvc;
	opens templates;

    requires ch.scaille.lib.annotations;
    requires ch.scaille.lib.utils;
    requires transitive ch.scaille.lib.generator.utils;
}