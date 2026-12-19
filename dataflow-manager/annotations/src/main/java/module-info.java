import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.dataflow.annotations {
    exports ch.scaille.dataflowmgr.annotations;
    requires org.jspecify;
}