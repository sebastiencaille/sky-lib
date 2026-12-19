import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.dataflow.generator {
    exports ch.scaille.dataflowmgr.generator.dictionary.java;
    exports ch.scaille.dataflowmgr.generator.writers.javaproc;
    exports ch.scaille.dataflowmgr.generator.writers.javarx;
    exports ch.scaille.dataflowmgr.generator.writers.dot;
    requires org.jspecify;
    requires ch.scaille.dataflow.model;
    requires ch.scaille.dataflow.annotations;
    requires ch.scaille.lib.generator.utils;
}