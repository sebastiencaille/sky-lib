package ch.scaille.tcwriter.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import ch.scaille.tcwriter.services.generators.visitors.HumanReadableVisitor;

class HumanReadableVisitorTest {

	@Test
	void testBlockFormattingSimple() {
		assertEquals("Hello world", HumanReadableVisitor.format("Hello %s", List.of("world")));
	}
	@Test
	void testBlockFormattingOptional() {
		assertEquals("Hello world", HumanReadableVisitor.format("Hello[ %srld]", List.of("wo")));
	}
	@Test
	void testBlockFormattingOptionalEmpty() {
		assertEquals("Hello", HumanReadableVisitor.format("Hello[ %srld]", List.of("")));
	}
	@Test
	void testBlockFormattingOptionalDefault() {
		assertEquals("Hello world", HumanReadableVisitor.format("Hello [%srld|world]", List.of("")));
	}
	@Test
	void testBlockFormattingEscape() {
		assertEquals("Hello[ rld]", HumanReadableVisitor.format("Hello\\[ %srld\\]", List.of("")));
	}
	@Test
	void testBlockFormattingOptionalEscape() {
		assertEquals("Hello [world", HumanReadableVisitor.format("Hello %s", List.of("[world")));
	}
}

