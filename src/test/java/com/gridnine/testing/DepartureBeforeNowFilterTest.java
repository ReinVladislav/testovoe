package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DepartureBeforeNowFilterTest {

    private final FlightFilter filter = new DepartureBeforeNowFilter();

    @Test
    void flightWithDepartureInPast_isExcluded() {
        LocalDateTime now = LocalDateTime.now();
        Flight flight = new Flight(List.of(
                new Segment(now.minusDays(1), now.plusHours(1))
        ));
        assertTrue(filter.filter(flight));
    }

    @Test
    void flightWithDepartureInFuture_isNotExcluded() {
        LocalDateTime future = LocalDateTime.now().plusDays(3);
        Flight flight = new Flight(List.of(
                new Segment(future, future.plusHours(2))
        ));
        assertFalse(filter.filter(flight));
    }

    @Test
    void multiSegmentFlight_excludedIfAnySegmentDepartsInPast() {
        LocalDateTime now = LocalDateTime.now();
        Flight flight = new Flight(List.of(
                new Segment(now.plusHours(1), now.plusHours(2)),
                new Segment(now.minusHours(1), now.plusHours(3)) // departs in the past
        ));
        assertTrue(filter.filter(flight));
    }

    @Test
    void flightWithNoSegments_isNotExcluded() {
        Flight flight = new Flight(Collections.emptyList());
        assertFalse(filter.filter(flight));
    }
}