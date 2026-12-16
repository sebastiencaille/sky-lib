import org.jspecify.annotations.NullMarked;

@NullMarked
module ch.scaille.testcase.writer.javatc.recorder {

    exports ch.scaille.tcwriter.javatc.recorder;
	
    requires transitive ch.scaille.testcase.writer.api;

    requires org.jspecify;
	requires org.aspectj.weaver;

}