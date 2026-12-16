import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.testcase.writer.core {
    exports ch.scaille.tcwriter.model.config;
    exports ch.scaille.tcwriter.persistence;
    exports ch.scaille.tcwriter.persistence.factory;
    exports ch.scaille.tcwriter.persistence.handlers.serdeser;
    exports ch.scaille.tcwriter.persistence.handlers.serdeser.mixins;
    exports ch.scaille.tcwriter.services.generators.visitors;
    exports ch.scaille.tcwriter.services.testexec;
    
    requires transitive ch.scaille.testcase.writer.model;
    requires transitive ch.scaille.lib.persistence;
    requires transitive ch.scaille.lib.javabeans;
    requires transitive ch.scaille.lib.annotations;
    requires transitive ch.scaille.lib.generator.utils;
	requires transitive tools.jackson.databind;
    
    requires com.fasterxml.jackson.annotation;
    requires tools.jackson.datatype.guava;
    requires tools.jackson.dataformat.yaml;
    requires com.google.common;
}