package ch.scaille.tcwriter.persistence;

import java.util.List;
import java.util.Optional;

import ch.scaille.generators.util.Template;
import ch.scaille.tcwriter.model.Metadata;
import ch.scaille.tcwriter.model.dictionary.TestDictionary;
import ch.scaille.tcwriter.model.testcase.TestCase;
import ch.scaille.util.persistence.Resource;
import org.jspecify.annotations.Nullable;

public interface IModelDao {

	Template readTemplate(String templateName);


    @Nullable String findDictionaryOfTestCase(String testcaseLocator);

    // ----------------------- Dictionary -----------------------
	@Nullable
	Metadata loadDictionaryMetadata(String identifier);

	List<Metadata> listDictionaries(@Nullable Metadata filter);

	Optional<TestDictionary> readTestDictionary(String dictionaryName);

	void writeTestDictionary(TestDictionary testDictionary);

	// ----------------------- Test case -----------------------

	@Nullable
	Metadata loadTestCaseMetadata(String identifier);

	List<Metadata> listTestCases(final Metadata dictionary);

	Optional<TestCase> readTestCase(String identifier, TestDictionary dictionary);

	void writeTestCase(String identifier, TestCase testCase);

	Resource<String> writeTestCaseCode(String identifier, String content);

}
