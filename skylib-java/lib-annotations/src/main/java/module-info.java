import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.lib.annotations {
    exports ch.scaille.annotations;
    requires org.jspecify;
}