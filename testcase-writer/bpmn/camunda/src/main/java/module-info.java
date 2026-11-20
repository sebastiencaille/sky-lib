import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.testcase.writer.bpmn.camunda {

    exports ch.scaille.tcwriter.bpmn.camunda;
	opens templates.camunda;
	
    requires ch.scaille.testcase.writer.bpmn.core;
    requires org.jspecify;
    requires org.apache.commons.lang3;

    requires org.junit.jupiter.api;
}