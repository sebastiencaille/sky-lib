package ch.scaille.tcwriter.model.testcase;

import ch.scaille.tcwriter.model.Default;
import ch.scaille.tcwriter.model.TestObjectDescription;
import ch.scaille.tcwriter.model.dictionary.ParameterNature;
import ch.scaille.tcwriter.model.dictionary.TestParameterFactory;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Objects;

import org.jspecify.annotations.Nullable;

/**
 * Reference to the value of a test's step
 */
@Getter
@Setter
public class TestReference extends TestParameterFactory {

    protected TestStep step;
    @Nullable
    protected String description;

    public TestReference(final TestStep step, final String name, @Nullable final String description) {
        super(name, name, ParameterNature.REFERENCE, Objects.requireNonNull(step.getAction().getReturnType()));
        this.step = step;
        this.description = description;
    }

    @Default
    @JsonCreator
    public TestReference(final String id, final String name,
                         String parameterType, @Nullable String description) {
        super(id, name, List.of(), List.of(), ParameterNature.REFERENCE, parameterType);
        this.description = description;
    }

    public TestReference rename(final String newName, @Nullable final String description) {
        super.setName(newName);
        this.description = description;
        return this;
    }

    public TestObjectDescription toDescription() {
        return new TestObjectDescription("[" + getName() + " from step " + getStep().getOrdinal() + "] " + description,
                Objects.requireNonNull(description, ""));
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
