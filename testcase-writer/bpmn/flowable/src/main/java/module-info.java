import org.jspecify.annotations.NullMarked;

@NullMarked
module testcase.writer.bpmn.flowable {
	
	exports ch.scaille.tcwriter.bpmn.flowable;
	opens templates.flowable; 
	
    requires testcase.writer.bpmn.core;
    requires org.jspecify;
    requires org.apache.commons.lang3;

}