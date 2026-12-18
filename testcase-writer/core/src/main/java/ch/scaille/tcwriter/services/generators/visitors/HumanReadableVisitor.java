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
		final var resultBuilder = new StringBuilder(replacedSegments.getFirst());
		for (int i = 1; i < replacedSegments.size(); i++) {
			final var current = replacedSegments.get(i);
			if ("[".equals(replacedSegments.get(i - 1))) {
				final var next = (i + 1 < emptySegments.size()) ? emptySegments.get(i + 1) : "";
				final var next2 = (i + 2 < emptySegments.size()) ? emptySegments.get(i + 2) : "";
				final var next3 = (i + 3 < emptySegments.size()) ? emptySegments.get(i + 3) : "";
				if (!current.equals(emptySegments.get(i))) {
					resultBuilder.append(current);
				} else if ("|".equals(next)) {
					resultBuilder.append(next2);
					i += 2;
				}
				if (!"]".equals(next) && !"]".equals(next3)) {
					throw new IllegalStateException("Missing ]");
				}
			} else if (!"|".equals(current) && !"[".equals(current) && !"]".equals(current)) {
				resultBuilder.append(current);
			}
		}
		return resultBuilder.toString()
				.replace("\\[", "[")
				.replace("\\]", "]")
				.replace("\\|", "|");
	}

	public String processAllSteps() {
		return tc.getSteps().stream().map(this::process).collect(joining("\n"));
	}

}
