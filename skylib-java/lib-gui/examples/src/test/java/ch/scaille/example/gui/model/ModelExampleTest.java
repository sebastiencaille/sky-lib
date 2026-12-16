package ch.scaille.example.gui.model;

import java.awt.EventQueue;
import java.lang.reflect.InvocationTargetException;
import java.time.Duration;

import ch.scaille.testing.testpilot.swing.page.PagePilot;
import lombok.extern.java.Log;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import ch.scaille.example.gui.TestObjectTableModel;
import ch.scaille.example.gui.model.impl.TableModelExampleView;
import ch.scaille.testing.testpilot.jupiter.DisabledIfHeadless;
import ch.scaille.testing.testpilot.swing.SwingPilot;

@ExtendWith(DisabledIfHeadless.class)
@Log
class ModelExampleTest {

	private static final int FIXED_COLUMN_WIDTH = 15;

	@Test
	void testExample() throws InvocationTargetException, InterruptedException {

		final var view = new TableModelExampleView[1];
		EventQueue.invokeAndWait(() -> {
			view[0] = new TableModelExampleView();
			view[0].setVisible(true);
		});

		final SwingPilot pilot = new SwingPilot(view[0])
                .configure(config -> config.defaultPollingTimeout(Duration.ofSeconds(1)));

		var page = PagePilot.of(pilot, ModelExamplePageComponents.class);

		page.listTable().failUnless().asserted(component -> {
			Assertions.assertEquals(FIXED_COLUMN_WIDTH, component.getColumn(TestObjectTableModel.Columns.A_SECOND_VALUE).getWidth());
			Assertions.assertEquals(component.getWidth() - FIXED_COLUMN_WIDTH, component.getColumn(TestObjectTableModel.Columns.A_FIRST_VALUE).getWidth());
		});
		page.listTable().failUnless().assertValue(0, 0, "One");
		page.listTable().failUnless().assertValue(1, 0, "Two");
		page.listTable().failUnless().assertValue(2, 0, "Three");
		page.listTable().failUnless().assertValue(3, 0, "Four");

		page.reverseOrder().failUnless().setSelected(true);
		page.listTable().failUnless().assertValue(3, 0, "One");
		page.listTable().failUnless().assertValue(2, 0, "Two");
		page.listTable().failUnless().assertValue(1, 0, "Three");
		page.listTable().failUnless().assertValue(0, 0, "Four");

		page.enableFilter().failUnless().setSelected(true);
		page.listTable().failUnless().assertValue(1, 0, "Two");
		page.listTable().failUnless().assertValue(0, 0, "Four");

		page.reverseOrder().failUnless().setSelected(false);
		page.listTable().failUnless().assertValue(0, 0, "Two");
		page.listTable().failUnless().assertValue(1, 0, "Four");

		page.enableFilter().failUnless().setSelected(false);
		page.listTable().failUnless().assertValue(0, 0, "One");
		page.listTable().failUnless().assertValue(1, 0, "Two");
		page.listTable().failUnless().assertValue(2, 0, "Three");
		page.listTable().failUnless().assertValue(3, 0, "Four");

		log.info(pilot.getActionReport().getFormattedReport());
	}

}
