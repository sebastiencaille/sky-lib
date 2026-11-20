package ch.scaille.tcwriter.server.dao;

import java.util.List;

import ch.scaille.tcwriter.model.Metadata;
import ch.scaille.tcwriter.model.dictionary.TestDictionary;
import ch.scaille.tcwriter.model.testcase.TestCase;
import ch.scaille.tcwriter.persistence.IModelDao;
import org.jspecify.annotations.Nullable;

public class TestCaseDao extends AbstractDao implements ITestCaseDao {

    public TestCaseDao(IModelDao modelDao) {
       super(modelDao);
    }

    @Override
    public List<Metadata> listAll(Metadata dictionary) {
        return modelDao.listTestCases(dictionary);
    }

    @Override
    @Nullable
    public Metadata loadMetadata(String testCaseName) {
        return modelDao.loadTestCaseMetadata(testCaseName);
    }

    @Override
    @Nullable
    public TestCase load(String testCaseId, TestDictionary dictionary) {
        return modelDao.readTestCase(testCaseId, dictionary).orElse(null);
    }

    @Override
    public void save(TestCase testCase) {
        modelDao.writeTestCase(testCase.getMetadata().getTransientId(), testCase);
    }
}
