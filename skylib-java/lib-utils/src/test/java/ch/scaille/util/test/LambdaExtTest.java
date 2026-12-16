package ch.scaille.util.test;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.scaille.util.helpers.LambdaExt;

class LambdaExtTest {

	private static final String STR = "https://www.google.com";

	private URI url() throws URISyntaxException {
		return new URI(STR);
	}

	private URI str2url(String url) throws URISyntaxException {
		return new URI(url);
	}

	private void consumeUrl(String u) {
		// noop
	}

	@Test
	void testCompile() throws URISyntaxException {
		Assertions.assertNotNull(LambdaExt.uncheckedR(this::url));
		Optional.of(STR).ifPresent(LambdaExt.uncheckedC(this::consumeUrl));
		Assertions.assertEquals(url(), LambdaExt.uncheck(this::url));
		Assertions.assertEquals(Optional.of(url()), Optional.of(STR).map(LambdaExt.uncheckedF(_ -> url())));

		Assertions.assertNotNull(LambdaExt.uncheckedR(this::url));
		Optional.of(STR).ifPresent(LambdaExt.uncheckedC(this::consumeUrl));
		Assertions.assertEquals(url(), LambdaExt.uncheck(this::url));
		Assertions.assertEquals(Optional.of(url()), Optional.of(STR).map(LambdaExt.uncheckedF(this::str2url)));
	}

	@Test()
	void testExceptionRaised() {
		Assertions.assertThrows(IllegalStateException.class, () -> LambdaExt.uncheck(() -> {
			throw new IOException("Test exception");
		}));
	}
}
