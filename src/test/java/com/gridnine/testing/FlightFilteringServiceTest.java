package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FlightFilteringServiceTest {

    private final FlightFilteringService service = new FlightFilteringService();

    @Test
    void applyFilter_removesOnlyMatchingFlights() {
        LocalDateTime future = LocalDateTime.now().plusDays(1);
        LocalDateTime past = LocalDateTime.now().minusDays(1);

        Flight futureFlight = new Flight(List.of(new Segment(future, future.plusHours(2))));
        Flight validFlight = new Flight(List.of(new Segment(past, past.plusHours(2))));

        List<Flight> result = service.applyFilter(
                List.of(validFlight, futureFlight),
                new DepartureBeforeNowFilter()
        );

        assertEquals(1, result.size());
        assertSame(validFlight, result.get(0));
    }

    @Test
    void applyFilters_chainsMultipleRulesSequentially() {
        LocalDateTime future = LocalDateTime.now().plusDays(1);
        LocalDateTime past = LocalDateTime.now().minusDays(1);

        Flight futureFlight = new Flight(List.of(new Segment(future, future.plusHours(2))));
        Flight pastFlight = new Flight(List.of(new Segment(past, past.plusHours(2))));
        Flight validFlight = new Flight(List.of(
                new Segment(past, past.plusHours(1)),
                new Segment(past.plusHours(4), past.plusHours(5))
        ));

        List<FlightFilter> rules = List.of(
                new DepartureBeforeNowFilter(),
                new GroundTimeExceedsFilter(Duration.ofHours(2))
        );

        List<Flight> result = service.applyFilters(
                List.of(validFlight, pastFlight, futureFlight),
                rules
        );

        assertEquals(1, result.size());
        assertSame(validFlight, result.get(0));
    }

    @Test
    void applyFilter_onEmptyList_returnsEmptyList() {
        List<Flight> result = service.applyFilter(List.of(), new DepartureBeforeNowFilter());
        assertTrue(result.isEmpty());
    }

    @Test
    void createFlights_sampleSet_matchesExpectedFilterCounts() {
        List<Flight> flights = FlightBuilder.createFlights();
        assertEquals(6, flights.size(), "sanity check on sample data size");

        assertEquals(1, service.applyFilter(flights, new DepartureBeforeNowFilter()).size());
        assertEquals(1, service.applyFilter(flights, new ArrivalBeforeDepartureFilter()).size());
        assertEquals(2, service.applyFilter(flights, new GroundTimeExceedsFilter(Duration.ofHours(2))).size());
    }
}