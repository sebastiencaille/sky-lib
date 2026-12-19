package ch.scaille.tcwriter.services.generators.visitors;

import static java.util.stream.Collectors.joining;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.jspecify.annotations.Nullable;

import com.google.common.annotations.VisibleForTesting;

import ch.scaille.tcwriter.model.IdObject;
import ch.scaille.tcwriter.model.dictionary.ParameterNature;
import ch.scaille.tcwriter.model.dictionary.TestParameterFactory;
import ch.scaille.tcwriter.model.testcase.TestCase;
import ch.scaille.tcwriter.model.testcase.TestParameterValue;
import ch.scaille.tcwriter.model.testcase.TestReference;
import ch.scaille.tcwriter.model.testcase.TestStep;

/**
 * Formats human-readable text.
 * <p>
 * The patterns:
 * <ul>
 * <li>[Hello %s World|Hello] will display "Hello my world" if %s is "my", or "Hello"</li>
 * <li>[Hello %s World] will display "Hello my world" if %s is "my", or nothing</li>
 * </ul>
 * 
 */
public class HumanReadableVisitor {

	private final TestCase tc;
	private final boolean withStepNumbers;

	public HumanReadableVisitor(final TestCase tc, final boolean withStepNumbers) {
		this.tc = tc;
		this.withStepNumbers = withStepNumbers;
	}

	public String process(final TestStep step) {
		var actorSummary = summaryOf(step.getActor(), null);
		if (actorSummary.isEmpty()) {
			actorSummary = summaryOf(step.getRole(), null);
		}
		final var result = new StringBuilder();
		if (withStepNumbers) {
			result.append(step.getOrdinal()).append(". ");
		}
		result.append("As ")
				.append(actorSummary)
				.append(", ")
				.append(summaryOf(step.getAction(),
						step.getParametersValue()
								.stream()
								.map(this::processTestParameter)
								.filter(Objects::nonNull)
								.toList()));

		return result.toString();
	}

	@Nullable
	private String processTestParameter(final TestParameterValue parameterValue) {
		return switch (parameterValue.getParameterValueFactory()) {
		case TestReference testRef ->
			"[" + testRef.toDescription().humanReadable() + ": " + parameterValue.getSimpleValue() + "]";
			
		case TestParameterFactory f when f.getNature() == ParameterNature.SIMPLE_TYPE &&
				(Boolean.class.getName().equals(f.getParameterType()) || Boolean.TYPE.getName().equals(f.getParameterType())) ->
			Boolean.TRUE.toString().equals(parameterValue.getSimpleValue()) ? "yes" : "no";
			
		case TestParameterFactory f when f.getNature() == ParameterNature.SIMPLE_TYPE ->
			parameterValue.getSimpleValue();
			
		case TestParameterFactory f when f.getNature() == ParameterNature.TEST_API ->
			processTestParameter(parameterValue, parameterValue.getParameterValueFactory()
					.getMandatoryParameters()
					.stream()
					.map(p -> processTestParameter(parameterValue.getComplexTypeValues().get(p.getId())))
					.toList());
		default ->
			"";
		};

	}

	private String processTestParameter(final TestParameterValue parameterValue, final List<@Nullable String> mandatoryParams) {
		final var optionals = new StringBuilder();
		var sep = "(";
		boolean hasOptionals = false;
		for (final var optionalParameter : parameterValue.getParameterValueFactory().getOptionalParameters()) {
			final var optionalParameterValue = parameterValue.getComplexTypeValues().get(optionalParameter.getId());
			if (optionalParameterValue == null) {
				continue;
			}
			optionals.append(sep).append(summaryOf(optionalParameter, null)).append(": ");
			if (optionalParameter.hasType()) {
				optionals.append(processTestParameter(optionalParameterValue));
			} else {
				optionals.append("yes");
			}
			sep = ", ";
			hasOptionals = true;
		}
		optionals.append(")");
		return summaryOf(parameterValue.getParameterValueFactory(), mandatoryParams) + ((hasOptionals) ? " " + optionals : "");
	}

	private String summaryOf(final IdObject idObject, @Nullable  final List<@Nullable String> list) {
		return format(tc.descriptionOf(idObject).humanReadable(), list);
	}

	private static List<String> remerge(String[] segments) {
		final var result = new ArrayList<String>();
		var builder = new StringBuilder();
		for (var segment: segments) {
			if ("[".equals(segment) || "|".equals(segment) || "]".equals(segment)) {
				result.add(builder.toString());
				result.add(segment);
				builder = new StringBuilder();
			} else {
				builder.append(segment);
			}
		}
		result.add(builder.toString());
		return result;
	}

	@VisibleForTesting
	public static String format(final String humanReadable, @Nullable final List<@Nullable String> paramsTexts) {
		final var escapedTexts = Objects.requireNonNullElseGet(paramsTexts, List::<String>of).stream()
			.map(text -> Objects.requireNonNullElse(text, "")
					.replace("[", "\\[")
					.replace("]", "\\]")
					.replace("|", "\\|"))
			.toArray();
		final var emptySegments = remerge(humanReadable.replace("%s", "").splitWithDelimiters("\\\\?[\\[\\]|]", 10));
		final var replacedSegments = remerge(humanReadable.formatted(escapedTexts).splitWithDelimiters("\\\\?[\\[\\]|]", 10));
		final var resultBuilder = new StringBuilder();
		while (!replacedSegments.isEmpty()) {
			final var currentReplaced = consumeNext(emptySegments, replacedSegments);
			if ("[".equals(currentReplaced)) {
				resultBuilder.append(processConditionalSegment(emptySegments, replacedSegments));
			} else {
				resultBuilder.append(currentReplaced);
			}
		}
		return resultBuilder.toString()
				.replace("\\[", "[")
				.replace("\\]", "]")
				.replace("\\|", "|");
	}

	private static String consumeNext(List<String> emptySegments, List<String> replacedSegments) {
		emptySegments.removeFirst();
		return replacedSegments.removeFirst();
	}

	private static String processConditionalSegment(List<String> emptySegments, List<String> replacedSegments) {
		final var currentReplaced = (replacedSegments.isEmpty()) ? "" : replacedSegments.removeFirst();
		final var currentEmpty = (emptySegments.isEmpty()) ? "" : emptySegments.removeFirst();
		var next = consumeNext(emptySegments, replacedSegments);
		final String emptyReplacement;
		if ("|".equals(next)) {
			emptyReplacement = consumeNext(emptySegments, replacedSegments);
			next =  consumeNext(emptySegments, replacedSegments);
		} else {
			emptyReplacement = "";
		}
		if (!"]".equals(next)) {
			throw new IllegalStateException("Missing ]");
		}
		if (!currentReplaced.equals(currentEmpty)) {
			return currentReplaced;
		} else {
			return emptyReplacement;
		}
	}

	public String processAllSteps() {
		return tc.getSteps().stream().map(this::process).collect(joining("\n"));
	}

}
