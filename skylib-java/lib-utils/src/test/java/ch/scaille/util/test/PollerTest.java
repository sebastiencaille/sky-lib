package ch.scaille.util.test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ch.scaille.util.helpers.Poller;

class PollerTest {

	@Test
	void testDuration() {

		final var delays = new ArrayList<Long>();

		final var poller = new Poller(Duration.ofMillis(500), Duration.ofMillis(100), _ -> Duration.ofMillis(100));
		poller.run(p -> {
			delays.add(p.getTimeTracker().elapsedTimeMs());
			return Optional.empty();
		}, _ -> false);
		System.out.println(delays);

		Assertions.assertEquals(5, poller.getExecutionCount(), "Exec count");
		Assertions.assertEquals(5, delays.size(), delays.toString());
	}

}
