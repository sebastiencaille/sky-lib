package ch.scaille.tcwriter.gui.steps;

import static ch.scaille.gui.swing.factories.SwingBindings.selection;
import static ch.scaille.gui.swing.jtable.TableColumnWithPolicy.fixedTextLength;
import static ch.scaille.gui.swing.jtable.TableColumnWithPolicy.percentOfAvailableSpace;

import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.Serial;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

import javax.swing.CellRendererPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;

import ch.scaille.gui.model.ListModel;
import ch.scaille.gui.model.views.ListViews;
import ch.scaille.gui.swing.SwingExt;
import ch.scaille.gui.swing.jtable.PolicyTableColumnModel;
import ch.scaille.gui.swing.jtable.TableColumnWithPolicy;
import ch.scaille.tcwriter.gui.frame.TCWriterController;
import ch.scaille.tcwriter.gui.steps.StepsTableModel.Column;
import ch.scaille.tcwriter.model.testcase.TestStep;
import ch.scaille.tcwriter.model.testexec.StepStatus;

public class StepsTable extends JPanel {

	@Serial
    private static final long serialVersionUID = -8912254280325934892L;

	private final StepsTableModel stepsTableModel;

	private final JTable stepsJTable;

	private final HumanReadableRenderer humanReadableRenderer = new HumanReadableRenderer();
	
	public StepsTable(final TCWriterController controller) {
		setLayout(new BorderLayout());
		
		final var model = controller.getModel();
		final var steps = new ListModel<>(ListViews.sorted(Comparator.comparingInt(TestStep::getOrdinal)));

		stepsTableModel = new StepsTableModel(model.getTestCase(), steps, controller.getTestRemoteControl());

		controller.getTestRemoteControl().setStepListener(
				(f, t) -> SwingUtilities.invokeLater(() -> stepsTableModel.stepExecutionUpdated(f - 1, t - 1)));

		stepsJTable = new JTable(stepsTableModel) {

			@Serial
            private static final long serialVersionUID = -3114512815335033791L;

			@Override
			protected void paintChildren(final Graphics g) {
				super.paintChildren(g);
				CellRendererPane toDraw = null;
				for (final var component : getComponents()) {
					if (component instanceof CellRendererPane pane) {
						toDraw = pane;
					}
				}
				Objects.requireNonNull(toDraw, "No renderer pane");
				for (int i = 0; i < getRowCount(); i++) {
					final var toPaintHR = getCellRect(i, 2, true);
					toPaintHR.width = getColumnModel().getTotalColumnWidth();
					toPaintHR.height = toPaintHR.height / 2;

					g.setColor(getBackground());
					g.setClip(toPaintHR.x, toPaintHR.y, toPaintHR.width - toPaintHR.x, toPaintHR.height);
					g.fillRect(toPaintHR.x, toPaintHR.y, toPaintHR.width - toPaintHR.x, toPaintHR.height);
					g.setColor(getGridColor().brighter());
					g.drawLine(toPaintHR.x, toPaintHR.y + toPaintHR.height - 1, toPaintHR.width,
							toPaintHR.y + toPaintHR.height - 1);

					final var component = prepareRenderer(humanReadableRenderer, i, 2);
					component.setSize(toPaintHR.getSize());
					g.setColor(getGridColor().brighter());

					toDraw.paintComponent(g, component, this, toPaintHR.x, toPaintHR.y, toPaintHR.width,
							toPaintHR.height, true);
				}

			}
		};
		stepsJTable.setName("StepsTable");
		stepsJTable.setRowHeight(stepsJTable.getRowHeight() * 2);

		// Setup columns
		final var columnModel = new PolicyTableColumnModel<StepsTableModel.Column>(stepsJTable);
		columnModel.install();
		Arrays.stream(Column.values()).forEach(c -> stepsJTable.getColumn(c).setCellRenderer(new StepsCellRenderer()));
		columnModel.configureColumn(TableColumnWithPolicy.fixedWidth(Column.BREAKPOINT, 20)
				.with(new StepStatusRenderer()));
		columnModel.configureColumn(
					fixedTextLength(Column.ORDINAL, 2, TableColumnWithPolicy.SAMPLE_NUMBERS,
						TableColumnWithPolicy.DEFAULT_MARGIN)
				.with(new StepIndexCellRenderer(steps)));
		columnModel.configureColumn(fixedTextLength(Column.ACTOR, 15)
				.with(new StepsCellRenderer()));
		columnModel.configureColumn(percentOfAvailableSpace(Column.SELECTOR, 50)
				.with(new StepsCellRenderer()));
		columnModel.configureColumn(percentOfAvailableSpace(Column.PARAM0, 50)
				.with(new StepsCellRenderer()));
		columnModel.configureColumn(fixedTextLength(Column.TO_VAR, 30)
				.with(new StepsCellRenderer()));

		stepsJTable.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				final var rowIndex = stepsJTable.rowAtPoint(e.getPoint());
				final var columnIndex = stepsJTable.columnAtPoint(e.getPoint());
				if (stepsJTable.getColumnModel().getColumn(columnIndex).getIdentifier() == Column.BREAKPOINT.name()) {
					final var editedStatus = (StepStatus)stepsJTable.getValueAt(rowIndex, columnIndex);
					editedStatus.setBreakPoint(!editedStatus.isBreakPoint());
					stepsTableModel.fireTableCellUpdated(rowIndex, columnIndex);
				}
			}
		});
		
		SwingExt.configureTableHeaders(stepsJTable);
		
		// Refresh table when step is updated
		final var selectedStepCtrl = model.getSelectedStep().bind(selection(stepsJTable, stepsTableModel));
		model.getSelectedStep().addListener(l -> {
			if (l.getOldValue() != null) {
				return;
			}
			selectedStepCtrl.pauseBinding();
			model.getSelectedStep().optional()
				.ifPresent(step -> {
					final int row = stepsTableModel.getRowOf(step);
					stepsTableModel.fireTableRowsUpdated(row, row + 1);
					selectedStepCtrl.resumeBinding();
				});
		});

		add(new JScrollPane(stepsJTable), BorderLayout.CENTER);

		model.getTestCase().listenActive(tc -> {
			steps.clear();
			steps.setValues(tc.getSteps());
		});

	}

}
