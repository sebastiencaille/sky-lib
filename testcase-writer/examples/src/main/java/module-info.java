import org.jspecify.annotations.NullMarked;

import ch.scaille.tcwriter.examples.ExampleConfigurationBootstrapService;
import ch.scaille.testing.api.TestBootstrapService;

@NullMarked
module ch.scaille.testcase.writer.examples {
	
	exports ch.scaille.tcwriter.examples;
	opens userResources.templates;

	requires ch.scaille.testcase.writer.core;
		
	requires ch.scaille.testcase.writer.api;
	requires ch.scaille.testcase.writer.gui;
	requires ch.scaille.testcase.writer.javatc.core;
	requires ch.scaille.testcase.writer.javatc.recorder;

	requires ch.scaille.lib.testing.core;
	requires ch.scaille.lib.testing.gui.pilot.selenium;
	requires ch.scaille.lib.javabeans;
	requires ch.scaille.lib.generator.utils;

    requires spring.beans;
    requires org.apiguardian.api;
	requires transitive org.junit.jupiter.api;

    provides TestBootstrapService with ExampleConfigurationBootstrapService;
	
}