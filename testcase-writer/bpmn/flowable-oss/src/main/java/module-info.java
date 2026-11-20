import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.testcase.writer.bpmn.flowable {
	
	exports ch.scaille.tcwriter.bpmn.flowable;
	opens templates.flowable_oss;
	
    requires ch.scaille.testcase.writer.bpmn.core;
    requires org.jspecify;
    requires org.apache.commons.lang3;

}