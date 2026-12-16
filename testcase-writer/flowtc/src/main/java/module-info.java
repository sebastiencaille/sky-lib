import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.testcase.writer.flowtc {
    requires ch.scaille.testcase.writer.model;
    requires velocity.engine.core;
    requires org.apache.commons.lang3;
	requires com.google.common;
}