import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.testcase.writer.gui.it {
	
	exports ch.scaille.tcwriter.it;
	exports ch.scaille.tcwriter.it.api;
	opens ch.scaille.tcwriter.it to ch.scaille.lib.utils;

	requires ch.scaille.lib.utils;
	requires ch.scaille.lib.testing.gui.pilot.swing; 
	
	requires ch.scaille.testcase.writer.api;
	requires ch.scaille.testcase.writer.javatc.core;
	requires ch.scaille.testcase.writer.core;
	requires ch.scaille.testcase.writer.gui;

	requires java.desktop;

	requires org.junit.jupiter.api;

}