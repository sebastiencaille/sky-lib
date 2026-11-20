import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.testcase.writer.bpmn.core {
    exports ch.scaille.tcwriter.bpmn.core;
    requires transitive ch.scaille.testcase.writer.model;
    requires transitive velocity.engine.core;
    requires org.apache.commons.lang3;
	requires com.google.common;
}