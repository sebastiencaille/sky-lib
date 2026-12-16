import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.testcase.writer.javatc.client {

	exports ch.scaille.tcwriter.javatc.testexec.client;
	
    requires transitive ch.scaille.testcase.writer.api;
	requires transitive ch.scaille.testcase.writer.model;
    
	requires transitive org.junit.jupiter.api;

    requires org.jspecify;    	
    requires org.aspectj.weaver;

}