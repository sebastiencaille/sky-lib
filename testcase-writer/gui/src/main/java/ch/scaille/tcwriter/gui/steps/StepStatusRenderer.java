package ch.scaille.tcwriter.gui.steps;

import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.io.Serial;

import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

import org.jspecify.annotations.Nullable;

import ch.scaille.gui.swing.TagComponent;
import ch.scaille.tcwriter.model.testexec.StepStatus;

public class StepStatusRenderer extends DefaultTableCellRenderer {

	@Serial
    private static final long serialVersionUID = -1362069937024272245L;
	private final JPanel renderer = new JPanel(new FlowLayout());

	public StepStatusRenderer() {
	}

	public JPanel getRenderer() {
		return renderer;
	}
	
	@Override
	public Component getTableCellRendererComponent(final JTable table, @Nullable final Object value, final boolean isSelected,
	                                               final boolean hasFocus, final int row, final int column) {
		renderer.removeAll();
		if (value == null) {
			renderer.setBackground(table.getBackground());
			return renderer;
		}
		final var status = (StepStatus) value;
		if (status.isBreakPoint()) {
			final var breakPoint = new TagComponent();
			breakPoint.setBackground(Color.BLUE.brighter());
			breakPoint.setText(" ");
			breakPoint.setSize(this.getSize());
			renderer.add(breakPoint);
		}
		final var executionColor = 
		switch (status.getState()) {
			case STARTED -> Color.CYAN;
			case OK -> Color.GREEN.darker();
			case FAILED -> Color.RED.darker();
			default -> null;
		};
		if (executionColor != null) {
			final var execution = new TagComponent();
			execution.setBackground(executionColor);
			renderer.add(execution);
		}
		if (status.getMessage() != null) {
			renderer.setToolTipText(status.getMessage());
		}
		return renderer;
	}

}
