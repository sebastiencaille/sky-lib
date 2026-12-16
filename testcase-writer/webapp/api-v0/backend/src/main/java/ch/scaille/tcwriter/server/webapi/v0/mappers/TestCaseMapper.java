package ch.scaille.tcwriter.server.webapi.v0.mappers;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import ch.scaille.tcwriter.generated.api.model.v0.TestCase;
import ch.scaille.tcwriter.generated.api.model.v0.TestParameterValue;
import ch.scaille.tcwriter.generated.api.model.v0.TestReference;
import ch.scaille.tcwriter.generated.api.model.v0.TestStep;
import ch.scaille.tcwriter.model.dictionary.StepClassifier;
import ch.scaille.tcwriter.model.dictionary.TestDictionary;
import ch.scaille.tcwriter.model.testexec.StepStatus;
import ch.scaille.tcwriter.persistence.handlers.serdeser.Deserializers;
import ch.scaille.tcwriter.persistence.handlers.serdeser.mixins.TestParameterValueMixin;
import ch.scaille.tcwriter.persistence.handlers.serdeser.mixins.TestReferenceMixin;
import ch.scaille.tcwriter.persistence.handlers.serdeser.mixins.TestStepMixin;
import ch.scaille.tcwriter.server.mappers.DefaultMappers;

import org.jspecify.annotations.Nullable;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;
import org.openapitools.jackson.nullable.JsonNullable;

@Mapper(unmappedTargetPolicy = ReportingPolicy.ERROR, 
	uses = { DefaultMappers.class, MetadataMapper.class })
public interface TestCaseMapper {

    TestCaseMapper MAPPER = Mappers.getMapper(TestCaseMapper.class);

    default JsonNullable<String> convertToDto(@Nullable StepClassifier model) {
        return model != null ? JsonNullable.of(model.name()) : JsonNullable.undefined();
    }

    default StepClassifier convertToModel(JsonNullable<Object> dto) {
        return dto.map(v -> StepClassifier.valueOf((String) v)).orElse(null);
    }

    StepStatus convertToDto(ch.scaille.tcwriter.model.testexec.StepStatus model);

    @Mapping(target = "actorRef", expression = "java(model.getActor().getId())")
    @Mapping(target = "roleRef", expression = "java(model.getRole().getId())")
    @Mapping(target = "actionRef", expression = "java(model.getAction().getId())")
    @Mapping(target = "humanReadable", ignore = true)
    TestStep convertToDto(ch.scaille.tcwriter.model.testcase.TestStep model);

    TestCase convertToDto(ch.scaille.tcwriter.model.testcase.TestCase model);

    @Mapping(target = "testParameterFactoryRef", expression = "java(model.getParameterValueFactory().getId())")
    TestParameterValue convertToDto(ch.scaille.tcwriter.model.testcase.TestParameterValue model);

    @Mapping(target = "testStepRef", expression = "java(Integer.toString(model.getStep().getOrdinal()))")
    TestReference convertToDto(ch.scaille.tcwriter.model.testcase.TestReference model);

    default ch.scaille.tcwriter.model.testcase.TestCase convertToModel(TestCase dto, TestDictionary dictionary) {
        final var exportReferences = new ArrayList<Consumer<ch.scaille.tcwriter.model.testcase.TestCase>>();
        final var testCase = convertToModelNoRef(dto, exportReferences);
        testCase.setDictionary(dictionary);
        exportReferences.forEach(ref -> ref.accept(testCase));
        testCase.republishReferences();
        return testCase;
    }

    @Mapping(target = "dictionary", ignore = true)
    @Mapping(target = "dynamicDescriptions", ignore = true)
    @Mapping(target = "metadata", defaultExpression = "java(new Metadata())")
    ch.scaille.tcwriter.model.testcase.TestCase convertToModelNoRef(TestCase dto,
                                                                    @Context List<Consumer<ch.scaille.tcwriter.model.testcase.TestCase>> exportReferences);

    default List<ch.scaille.tcwriter.model.testcase.TestStep> convertStepsToModel(List<TestStep> dto,
                                                                                  @Context List<Consumer<ch.scaille.tcwriter.model.testcase.TestCase>> exportReferences) {
        return dto.stream().map(step -> convertToModel(step, exportReferences)).toList();
    }

    @Mapping(target = "actor", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "action", ignore = true)
    @Mapping(target = "classifier", defaultExpression = "java(StepClassifier.ACTION)")
    ch.scaille.tcwriter.model.testcase.TestStep convertToModelNoRef(TestStep dto,
                                                                    @Context List<Consumer<ch.scaille.tcwriter.model.testcase.TestCase>> exportReferences);

    default ch.scaille.tcwriter.model.testcase.TestStep convertToModel(TestStep dto,
                                                                       @Context List<Consumer<ch.scaille.tcwriter.model.testcase.TestCase>> exportReferences) {
        final var testStep = convertToModelNoRef(dto, exportReferences);
        exportReferences.add(resolver(ch.scaille.tcwriter.model.testcase.TestStep.class, TestStepMixin.ACTOR_REF,
                testStep, dto.getActorRef()));
        exportReferences.add(resolver(ch.scaille.tcwriter.model.testcase.TestStep.class, TestStepMixin.ROLE_REF,
                testStep, dto.getRoleRef()));
        exportReferences.add(resolver(ch.scaille.tcwriter.model.testcase.TestStep.class, TestStepMixin.ACTION_REF,
                testStep, dto.getActionRef()));
        return testStep;
    }

    @DoIgnore
    @Mapping(target = "step", ignore = true)
    @Mapping(target = "parameterType", defaultValue = "java.lang.String")
    ch.scaille.tcwriter.model.testcase.TestReference convertToModelNoRef(TestReference dto,
                                                                         @Context List<Consumer<ch.scaille.tcwriter.model.testcase.TestCase>> exportReferences);

    default ch.scaille.tcwriter.model.testcase.TestReference convertToModel(@Nullable TestReference dto,
                                                                            @Context List<Consumer<ch.scaille.tcwriter.model.testcase.TestCase>> exportReferences) {
        if (dto == null) {
            return null;
        }
        final var reference = convertToModelNoRef(dto, exportReferences);
        exportReferences.add(resolver(ch.scaille.tcwriter.model.testcase.TestReference.class, TestReferenceMixin.STEP_REF,
            reference, dto.getTestStepRef()));
        return reference;
    }

    @DoIgnore
    @Mapping(target = "derivate", ignore = true)
    @Mapping(target = "parameterValueFactory", ignore = true)
    @Mapping(target = "simpleValue", defaultValue = "")
    ch.scaille.tcwriter.model.testcase.TestParameterValue convertToModelNoRef(TestParameterValue dto,
                                                                              @Context List<Consumer<ch.scaille.tcwriter.model.testcase.TestCase>> exportReferences);


    default ch.scaille.tcwriter.model.testcase.TestParameterValue convertToModel(TestParameterValue dto,
                                                                                 @Context List<Consumer<ch.scaille.tcwriter.model.testcase.TestCase>> exportReferences) {
        final var parameterValue = convertToModelNoRef(dto, exportReferences);
        exportReferences.add(resolver(ch.scaille.tcwriter.model.testcase.TestParameterValue.class, TestParameterValueMixin.TEST_PARAMETER_FACTORY_REF,
                parameterValue, dto.getTestParameterFactoryRef()));
        return parameterValue;
    }

    default List<ch.scaille.tcwriter.model.testcase.TestParameterValue> convertParameterValuesToModel(List<TestParameterValue> dto,
                                                                                                      @Context List<Consumer<ch.scaille.tcwriter.model.testcase.TestCase>> exportReferences) {
        return dto.stream().map(value -> convertToModel(value, exportReferences)).toList();
    }
    //ch.scaille.tcwriter.model.testcase.TestParameterValue.class
    // TestParameterValueMixin.TEST_PARAMETER_FACTORY_REF
    private <T> Consumer<ch.scaille.tcwriter.model.testcase.TestCase> resolver(Class<T> clazz, String refKind,
                                                                               Object beanClass, @Nullable String refName) {
        return Deserializers.getTestCaseHandler(clazz, refKind)
                .orElseThrow(() -> new IllegalStateException("Handler not found: " + refName))
                .of(beanClass, refName);
    }

}
