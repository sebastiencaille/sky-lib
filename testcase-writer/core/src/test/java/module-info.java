module ch.scaille.testcase.writer.core.test {
    opens ch.scaille.tcwriter.tests to org.junit.platform.commons;

    requires ch.scaille.testcase.writer.core;
    requires org.junit.jupiter.api;
}