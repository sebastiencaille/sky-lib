package ch.scaille.tcwriter.javatc.generators;

import static ch.scaille.tcwriter.persistence.factory.DaoFactory.homeFolder;
import static ch.scaille.util.helpers.LambdaExt.uncheckedC;
import static java.util.List.of;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Objects;

import ch.scaille.generators.util.GenerationMetadata;
import ch.scaille.generators.util.Template;
import ch.scaille.tcwriter.javatc.visitors.TestCaseToJavaVisitor;
import ch.scaille.tcwriter.model.TestCaseException;
import ch.scaille.tcwriter.model.testcase.TestCase;
import ch.scaille.tcwriter.persistence.IModelDao;
import ch.scaille.tcwriter.persistence.factory.DaoFactory;
import ch.scaille.util.helpers.ArgsParser;
import lombok.Builder;
import org.jspecify.annotations.Nullable;

public class TestCaseToJava {

    @Builder
	public static class Args {
		@Builder.Default
		public String configuration = "default";

		@Nullable
		public String tcDictionary;

		public String tcTemplate;

		public String testCase;
	}

	public TestCaseToJava(IModelDao modelDao) {
		this.modelDao = modelDao;
	}

	private final IModelDao modelDao;

	public Template generate(TestCase tc, GenerationMetadata generationMetadata) throws TestCaseException {
		return new TestCaseToJavaVisitor(this.modelDao.readTemplate(tc.getDictionary().template())).visitTestCase(tc, generationMetadata);
	}

	static void main(String[] args) throws IOException, TestCaseException {
		final var generationMetadata = GenerationMetadata.fromCommandLine(TestCaseToJava.class, args);
		final var mainArgs = ArgsParser.forBuilder(Args::builder) 
            .optionalArgument(of("--config", "-c"), "Name of configuration", Args.ArgsBuilder::configuration)
            .optionalArgument(of("--dictionary", "-d"), "Name of test case dictionary", Args.ArgsBuilder::tcDictionary)
            .requiredArgument(of( "--template", "-t"), "Name of test case template",  Args.ArgsBuilder::tcTemplate)
            .requiredArgument(of( "--testcase", "-tc"), "Name of test case",  Args.ArgsBuilder::testCase)
            .parse(args)
            .build();
		
		final var tcFile = mainArgs.testCase;

		final var daoFactory = DaoFactory.withFolder(homeFolder());
		final var modelDao = daoFactory.modelDao();
		final var testDictionary = modelDao
				.readTestDictionary(Objects.requireNonNullElseGet(mainArgs.tcDictionary,
						() -> modelDao.findDictionaryOfTestCase(tcFile)))
				.orElseThrow(FileNotFoundException::new);
		testDictionary.overrideTemplate(mainArgs.tcTemplate);
		final var testCase = modelDao.readTestCase(tcFile, testDictionary)
				.orElseThrow(FileNotFoundException::new);

		new TestCaseToJava(modelDao).generate(testCase, generationMetadata)
				.writeTo(uncheckedC(tc -> modelDao.writeTestCaseCode(tcFile, tc)));
	}

}
