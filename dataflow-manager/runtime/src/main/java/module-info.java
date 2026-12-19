import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.dataflow.runtime {
    exports ch.scaille.dataflowmgr.runtime.rx;
    requires org.jspecify;
    requires ch.scaille.lib.utils;
    requires io.reactivex.rxjava3;
}