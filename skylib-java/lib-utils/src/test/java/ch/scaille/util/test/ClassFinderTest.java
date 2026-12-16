package ch.scaille.util.test;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.scaille.util.helpers.ClassFinder;
import ch.scaille.util.helpers.ClassFinder.URLClassFinder;
import ch.scaille.util.helpers.ClassLoaderHelper;

class ClassFinderTest {

	public static class TestClassFinder extends URLClassFinder {
		protected TestClassFinder(URL[] urls) {
			super(urls);
		}

		public class TestFsScanner extends FsScanner {
			@Override
			protected String packageLocationOf(URI uri, String aPackage) {
				return super.packageLocationOf(uri, aPackage);
			}

			@Override
			public URI rootOf(URI uri) {
				return super.rootOf(uri);
			}

		}

		public TestFsScanner scanner() {
			return new TestFsScanner();
		}
	}

	@ParameterizedTest
	@CsvSource({ //
			"file:/C:/toto/myPackage,file:/,C:/toto", // windows
			"file:/toto/myPackage,file:/,/toto", // Unix
			"jar:file:/toto.jar!/myPackage,jar:file:/toto.jar,/" // jar
	})
	void testUriTransformation(String urlPackageLocation, String fsRoot, String fsPackageLocation)
			throws URISyntaxException, IOException {
		try (var finder = new TestClassFinder(new URL[0])) {
			final var scanner = finder.scanner();
			final var testUri = new URI(urlPackageLocation);
			Assertions.assertEquals(URI.create(fsRoot), scanner.rootOf(testUri));
			Assertions.assertEquals(fsPackageLocation, scanner.packageLocationOf(testUri, "myPackage"));
		}
	}

	@Test
	void testScan() throws IOException {
		try (var finder = ClassFinder.of(ClassLoaderHelper.appClassPath())) {
			Assertions.assertEquals(1,
					finder.withPackages("ch.scaille.util").scan().filter(c -> c.equals(ClassFinderTest.class)).count());
		}
	}
}
