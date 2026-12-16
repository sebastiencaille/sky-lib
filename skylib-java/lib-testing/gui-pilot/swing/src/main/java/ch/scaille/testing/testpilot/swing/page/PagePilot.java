package ch.scaille.testing.testpilot.swing.page;

import ch.scaille.testing.testpilot.ComponentProxy;
import ch.scaille.testing.testpilot.swing.SwingPilot;
import ch.scaille.util.helpers.LambdaExt;

/**
 * Inspired by the Selenium's Page concept
 * 
 * @author scaille
 *
 */
public class PagePilot {

    public static <T> T of(SwingPilot pilot, Class<T> componentIface) {
		return ComponentProxy.forPage(componentIface, ByName.class,
				(ann, _, _, returnType) ->
						LambdaExt.uncheck(
								() -> returnType.getConstructor(SwingPilot.class, String.class).newInstance(pilot, ann.value()),
								(ReflectiveOperationException e) -> { throw new IllegalArgumentException("Failed to invoke constructor of " + returnType + "(SwingPilot pilot, String name)", e); }));
	}

}
