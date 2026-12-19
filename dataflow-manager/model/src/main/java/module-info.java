import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.dataflow.model {
    exports ch.scaille.dataflowmgr.model;
    exports ch.scaille.dataflowmgr.model.flowctrl;
    requires org.jspecify;
    requires ch.scaille.lib.utils;
}