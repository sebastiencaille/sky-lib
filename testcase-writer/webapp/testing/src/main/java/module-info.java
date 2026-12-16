import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.testcase.writer.webapp.tests {
	
	exports ch.scaille.tcwriter.it;
	exports ch.scaille.tcwriter.it.testcontainer;
	
	requires spring.context;
	requires spring.beans;

	requires ch.scaille.lib.testing.gui.pilot.selenium;
	requires ch.scaille.lib.utils;
	requires testcontainers;
	requires com.github.dockerjava.api;
	requires jdk.compiler;

}