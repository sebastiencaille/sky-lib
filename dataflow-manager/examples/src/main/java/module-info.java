import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.dataflow.examples {
    requires org.jspecify;
    requires ch.scaille.dataflow.runtime;
    requires ch.scaille.dataflow.annotations;
    requires ch.scaille.dataflow.generator;
    requires ch.scaille.lib.utils;
    requires ch.scaille.lib.generator.utils;
    requires ch.scaille.dataflow.model;
}