package ch.scaille.tcwriter.gui.steps;

import java.awt.Component;
import java.awt.Font;
import java.io.Serial;

import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

final class HumanReadableRenderer extends DefaultTableCellRenderer {
	@Serial
	private static final long serialVersionUID = 2857485822815100155L;

	@Override
	public Component getTableCellRendererComponent(final JTable table, final Object value,
			final boolean isSelected, final boolean hasFocus, final int row, final int column) {
		super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
		setText(((StepsTableModel) table.getModel()).getHumanReadable(row));
		setFont(getFont().deriveFont(Font.BOLD));
		return this;
	}
}