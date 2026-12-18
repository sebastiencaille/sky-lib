package ch.scaille.tcwriter.javatc.generators;

import static ch.scaille.tcwriter.persistence.factory.DaoFactory.homeFolder;
import static java.util.List.of;

import java.util.stream.Collector;

import ch.scaille.generators.util.AbstractGenerator;
import ch.scaille.tcwriter.annotations.TCActors;
import ch.scaille.tcwriter.annotations.TCRole;
import ch.scaille.tcwriter.javatc.visitors.ClassToDictionaryVisitor;
import ch.scaille.tcwriter.model.dictionary.TestDictionary;
import ch.scaille.tcwriter.persistence.factory.DaoFactory;
import ch.scaille.util.helpers.ArgsParser;
import ch.scaille.util.helpers.ClassFinder;
import lombok.Builder;

public class JavaToDictionary extends AbstractGenerator<TestDictionary> {

	private final String classifier;

    @Builder
	public static class Args {
		@Builder.Default
		public String configuration = "default";

		public String sourcePackage;

		public String classifier;
}

	public static Collector<Class<?>, ?, TestDictionary> toDictionary(String classifier) {
		return generate(() -> new JavaToDictionary(classifier));
	}

	protected JavaToDictionary(String classifier) {
		super();
		this.classifier = classifier;
	}

	public JavaToDictionary(String classifier, final Class<?>... tcClasses) {
		super(tcClasses);
		this.classifier = classifier;
	}

	@Override
	public TestDictionary generate() {
		return new ClassToDictionaryVisitor(classifier, classes.toArray(new Class<?>[0])).visit();
	}

	static void main(final String[] args) {
		final var mainArgs = ArgsParser.forBuilder(Args::builder)
                .optionalArgument(of("-c", "--configName"), "Name of configuration", Args.ArgsBuilder::configuration)
                .requiredArgument(of("-sp", "--sourcePackage"), "Source package", Args.ArgsBuilder::sourcePackage)
                .requiredArgument(of("-d", "--dictionaryName"), "Name of dictionary", Args.ArgsBuilder::classifier)
                .parse(args)
                .build();
                
		final var daoFactory = DaoFactory.withFolder(homeFolder());
		daoFactory.configDao().setConfiguration(mainArgs.configuration);
		
		final var persister = daoFactory.modelDao();
		final var dictionary = ClassFinder.ofCurrentThread()
				.withPackages(mainArgs.sourcePackage)
				.withAnnotation(TCRole.class, ClassFinder.Policy.CLASS_ONLY)
				.withAnnotation(TCActors.class, ClassFinder.Policy.CLASS_ONLY)
				.scan()
				.collect(toDictionary(mainArgs.classifier));
		dictionary.getMetadata().setTransientId(mainArgs.classifier);
		persister.writeTestDictionary(dictionary);
	}

}
