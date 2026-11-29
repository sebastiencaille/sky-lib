import org.jspecify.annotations.NullMarked;

@NullMarked
module testcase.writer.bpmn.camunda.test {

    opens ch.scaille.tcwriter.bpmn.camunda.test to org.junit.platform.commons, velocity.engine.core;

    requires org.jspecify;

    requires testcase.writer.bpmn.camunda;
    requires testcase.writer.bpmn.core;
    requires testcase.writer.examples;

    requires velocity.engine.core;

    requires org.junit.jupiter.api;

}