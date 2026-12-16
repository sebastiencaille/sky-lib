package ch.scaille.util.test;

import static java.util.List.of;

import ch.scaille.util.test.ArgsParserTest.CodeGeneratorParams.CodeGeneratorParamsBuilder;
import ch.scaille.util.helpers.ArgsParser;
import lombok.Builder;
import lombok.Getter;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ArgsParserTest {
    @Getter
    @Builder
    public static class CodeGeneratorParams {

        private String classPathFolder;

        @Nullable
        private String targetFolder;

        private int intParam;

    }

    @Test
    void testArgs() {
        final var parsedArgs = ArgsParser.forBuilder(CodeGeneratorParams::builder)
                .requiredArgument(of("-cp", "--cpFolder"), "Class path",
                        CodeGeneratorParamsBuilder::classPathFolder)
                .requiredArgument(of("-i", "--int"), "an int",
                        ArgsParser.toInt(CodeGeneratorParamsBuilder::intParam))
                .parse("-cp", "myclasspath", "-i", "99");
        Assertions.assertEquals("myclasspath", parsedArgs.classPathFolder);
        Assertions.assertEquals(99, parsedArgs.intParam);
    }

}
