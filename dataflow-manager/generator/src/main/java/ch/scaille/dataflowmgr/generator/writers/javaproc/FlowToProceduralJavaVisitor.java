package ch.scaille.dataflowmgr.generator.writers.javaproc;

import static java.util.stream.Collectors.joining;

import java.util.HashMap;
import java.util.Set;

import ch.scaille.dataflowmgr.generator.writers.AbstractJavaFlowVisitor;
import ch.scaille.dataflowmgr.generator.writers.FlowGeneratorVisitor;
import ch.scaille.dataflowmgr.model.Call;
import ch.scaille.dataflowmgr.model.ExternalAdapter;
import ch.scaille.dataflowmgr.model.Flow;
import ch.scaille.generators.util.JavaCodeGenerator;
import ch.scaille.generators.util.Template;

public class FlowToProceduralJavaVisitor extends AbstractJavaFlowVisitor {

	private final JavaCodeGenerator<RuntimeException> generator = JavaCodeGenerator.inMemory();

	private final FlowGeneratorVisitor<Object> flowGeneratorVisitor = new FlowGeneratorVisitor<>();

	public FlowToProceduralJavaVisitor(final Flow flow, final String packageName, final Template template) {
		super(flow, packageName, template);
		flowGeneratorVisitor.register(new ConditionalFlowCtrlGenerator(this, generator));
		flowGeneratorVisitor.register(new ProcessorCallGenerator(this, generator));
	}

	public Template process() {

		availableVars.add(new CallVariable(Flow.ENTRY_POINT, flow.getEntryPointType(), Flow.ENTRY_POINT));

		super.processFlow();

		final var templateProperties = new HashMap<String, String>();
		templateProperties.put("package", packageName);
		templateProperties.put("flow.name", flow.getName());
		templateProperties.put("flow.input", flow.getEntryPointType());
		templateProperties.put("flow.output", "void");
		templateProperties.put("flow.code", generator.toString());
		templateProperties.put("imports", imports.stream().map(i -> "import " + i + ";").collect(joining("\n")));
		return template.apply(templateProperties, JavaCodeGenerator.toSourceFilename(packageName, flow.getName()), null);
	}

	@Override
	protected void process(final CallContext context) {
		appendInfo(generator, context.processor).eol();

		availableVars.add(new CallVariable(context.outputDataPoint, context.getProcessorCall().getReturnType(),
				context.outputDataPoint));

		flowGeneratorVisitor.generateFlow(context, null);
		generator.eol();
	}

	void visitExternalAdapters(final CallContext context, final Set<ExternalAdapter> externalAdapter) {
		for (final var adapter : externalAdapter) {
			final var adapterVariable = new CallVariable(adapter, varNameOf(context.processor, adapter));
			appendNewVarAndCall(context, adapterVariable.codeVariable, adapter);
			availableVars.add(adapterVariable);
		}
	}

	public void appendNewVariable(final String variableName, final Call call) {
		var returnType = call.getReturnType();
		if (returnType.startsWith("java.lang")) {
			returnType = returnType.substring("java.lang".length() + 1);
		}
		generator.appendIndented(returnType).append(" ").append(variableName);
	}

	void appendCall(final CallContext context, final Call call) {
		generator.appendMethodCall("this", call.getCall(), guessParameters(context, call).toList()).eos();
	}

	private void appendNewVarAndCall(final CallContext context, final String variableName, final Call call) {
		if (call.hasReturnType()) {
			appendNewVariable(variableName, call);
			generator.append(" = ");
		} else {
			generator.appendIndent();
		}
		appendCall(context, call);
	}

}
