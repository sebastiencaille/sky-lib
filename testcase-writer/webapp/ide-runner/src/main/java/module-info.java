import org.jspecify.annotations.NullMarked;

@NullMarked 
module ch.scaille.testcase.writer.webapp.ide.runner {

    opens javatc_resources;

    requires ch.scaille.testcase.writer.webapp.backend;
	requires ch.scaille.testcase.writer.webapp.api.v0_.backend;

    requires spring.boot;
    requires spring.boot.autoconfigure;

}