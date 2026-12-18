package ch.scaille.generators.util;

import static java.util.List.of;

import java.nio.file.Path;

import ch.scaille.util.helpers.ArgsParser;
import lombok.Builder;
import org.jspecify.annotations.Nullable;

import ch.scaille.util.helpers.JavaExt;
import lombok.Getter;


@Getter
@Builder
public class CodeGeneratorParams implements ICodeGeneratorParams {

	private String classPathFolder;

	@Builder.Default
	private String targetFolder = "src/main/java";

	private String scanPackage;

	@Nullable
	private String targetPackage;
    
	public static CodeGeneratorParams parse(final String[] args) {
        return ArgsParser.forBuilder(CodeGeneratorParams::builder)
                .requiredArgument(of("-cp", "--cpFolder"), "ClassPath folder", CodeGeneratorParamsBuilder::classPathFolder)
                .requiredArgument(of("-sp", "--scanPackage"), "Scanned java package (like, ch.scaille...)", CodeGeneratorParamsBuilder::scanPackage)
                .optionalArgument(of("-t", "--targetFolder"), "Generated code target folder", CodeGeneratorParamsBuilder::targetFolder)
                .optionalArgument(of("-tp", "--option"), "Target java package", CodeGeneratorParamsBuilder::targetPackage)
                .parse(args)
                .build();
	}

	public static Path mavenTargetFolderOf(Class<?> clazz) {
		return JavaExt.locationOf(clazz).resolve("..");
	}
}
