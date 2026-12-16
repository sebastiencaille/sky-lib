import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.lib.gui.examples {
 
	exports ch.scaille.example.gui.tools to org.hibernate.validator;
	opens ch.scaille.example.gui.tools to ch.scaille.lib.utils;
	opens ch.scaille.example.util.dao.metadata to ch.scaille.lib.utils;
	
	requires java.desktop;
    requires ch.scaille.lib.utils;
    requires ch.scaille.lib.annotations;
    requires ch.scaille.lib.javabeans;
    requires ch.scaille.lib.gui;
    requires ch.scaille.lib.gui.validation;
    requires jakarta.annotation;

}