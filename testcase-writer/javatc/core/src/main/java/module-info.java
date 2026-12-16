import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.testcase.writer.javatc.core {

	exports ch.scaille.tcwriter.persistence.testexec;
    exports ch.scaille.tcwriter.javatc.testexec;
    exports ch.scaille.tcwriter.javatc.generators;
    exports ch.scaille.tcwriter.javatc.visitors;
    exports ch.scaille.tcwriter.javatc.recorderimpl;

    opens aop.templates;
    
    requires transitive ch.scaille.testcase.writer.api;
    requires transitive ch.scaille.testcase.writer.model;
    requires transitive ch.scaille.testcase.writer.core;
    requires transitive ch.scaille.testcase.writer.javatc.recorder;

    requires transitive ch.scaille.lib.generator.utils;

	requires org.aspectj.weaver;

    requires ch.scaille.lib.annotations;
    requires ch.scaille.lib.utils;
    
    requires com.google.common;

}