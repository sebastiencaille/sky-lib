package ch.scaille.dataflowmgr.generator.writers;

import java.util.ArrayList;
import java.util.List;

import ch.scaille.dataflowmgr.generator.writers.AbstractFlowVisitor.CallContext;
import ch.scaille.dataflowmgr.generator.writers.IFlowGenerator.BaseGenContext;
import org.jspecify.annotations.Nullable;

public class FlowGeneratorVisitor<T> {

	protected final List<IFlowGenerator<T>> flowGenerators = new ArrayList<>();

	public void register(IFlowGenerator<T> flowCtrl) {
		flowGenerators.add(flowCtrl);
	}

	public void generateFlow(final CallContext context, T genContext) {
		new BaseGenContext<>(getFlowGenerators(context), genContext).run(context);
	}

	private List<IFlowGenerator<T>> getFlowGenerators(CallContext context) {
		return flowGenerators.stream().filter(g -> g.matches(context)).toList();
	}

}
