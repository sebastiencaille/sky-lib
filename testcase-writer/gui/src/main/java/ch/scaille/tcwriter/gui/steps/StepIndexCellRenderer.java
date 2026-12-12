package ch.scaille.tcwriter.gui.steps;

import java.awt.Color;
import java.awt.Component;
import java.io.Serial;

import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

import ch.scaille.gui.model.ListModel;
import ch.scaille.tcwriter.model.testcase.TestStep;

class StepIndexCellRenderer extends DefaultTableCellRenderer {
	private final ListModel<TestStep> steps;
	@Serial
	private static final long serialVersionUID = -8917034957019159554L;

	StepIndexCellRenderer(ListModel<TestStep> steps) {
		this.steps = steps;
	}

	@Override
	public Component getTableCellRendererComponent(JTable table, Object obj, boolean var3,
			boolean var4, int row, int col) {
		super.getTableCellRendererComponent(table, obj, var3, var4, row, col);
		final var classifier = steps.getElementAt(row).getClassifier();
		if (classifier == null) {
			return this;
		}
		setBackground(switch (classifier) {
			case PREPARATION -> Color.CYAN;
			case ACTION -> Color.ORANGE;
			case CHECK -> Color.GREEN;
		});
		return this;
	}
}