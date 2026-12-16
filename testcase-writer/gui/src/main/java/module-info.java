import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.testcase.writer.gui {
	exports ch.scaille.tcwriter.gui.frame;
	exports ch.scaille.tcwriter.gui.steps;
	
	opens translations;
	
    requires transitive ch.scaille.testcase.writer.core;
    requires transitive ch.scaille.testcase.writer.javatc.core;

    requires ch.scaille.testcase.writer.api;

    requires ch.scaille.lib.gui;
    requires ch.scaille.lib.javabeans;
    requires ch.scaille.lib.utils;
    requires com.google.common;

}