package ch.scaille.gui.swing;

import java.awt.Point;

import javax.swing.JTable;

import org.jspecify.annotations.Nullable;

import ch.scaille.gui.swing.model.ListModelTableModel;
import ch.scaille.javabeans.properties.ListProperty;
import ch.scaille.javabeans.properties.ObjectProperty;

/**
 * Popup on JTable with a ListModelTableModel
 * <p>
 * Provides object at the line the popup was opened.
 * 
 * @author Sebastien Caille
 * 
 * @param <T>
 */
public abstract class AbstractJTablePopup<T> extends AbstractPopup<T> {

	private final JTable table;
	private final ListModelTableModel<T, ?> model;
	@Nullable
	private final ListProperty<T> selections;

	protected AbstractJTablePopup(final JTable table, final ListModelTableModel<T, ?> model,
	                              @Nullable final ObjectProperty<@Nullable T> lastSelected,
	                              @Nullable final ListProperty<T> selections) {
		super(lastSelected);
		this.table = table;
		this.model = model;
		this.selections = selections;
	}

	@Override
	protected T getValueForPopup(final Point p) {
		final var objectToSelect = model.getObjectAtRow(table.rowAtPoint(p));
		var selected = selections != null && selections.getValue() != null
				&& selections.getValue().contains(objectToSelect);
		selected |= lastSelected != null && lastSelected.getValue() == objectToSelect;

		if (!selected) {
			final var index = model.getRowOf(objectToSelect);
			table.getSelectionModel().setSelectionInterval(index, index);
		}
		return objectToSelect;
	}

}
