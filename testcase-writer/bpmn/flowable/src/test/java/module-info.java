import org.jspecify.annotations.NullMarked;

@NullMarked
module testcase.writer.bpmn.flowable.test {

	opens ch.scaille.tcwriter.bpmn.flowable.test to org.junit.platform.commons, velocity.engine.core;

    requires testcase.writer.bpmn.flowable;
    requires testcase.writer.bpmn.core;
    requires testcase.writer.examples;
    requires org.jspecify;
    requires org.apache.commons.lang3;
    requires org.junit.jupiter.api;

}