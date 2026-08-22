package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ArrivalBeforeDepartureFilterTest {

    private final FlightFilter filter = new ArrivalBeforeDepartureFilter();

    @Test
    void segmentArrivingBeforeDeparture_isExcluded() {
        LocalDateTime base = LocalDateTime.now().plusDays(1);
        Flight flight = new Flight(List.of(
                new Segment(base, base.minusHours(6))
        ));
        assertTrue(filter.filter(flight));
    }

    @Test
    void normalSegment_isNotExcluded() {
        LocalDateTime base = LocalDateTime.now().plusDays(1);
        Flight flight = new Flight(List.of(
                new Segment(base, base.plusHours(2))
        ));
        assertFalse(filter.filter(flight));
    }

    @Test
    void multiSegmentFlight_excludedIfAnySegmentInvalid() {
        LocalDateTime base = LocalDateTime.now().plusDays(1);
        Flight flight = new Flight(List.of(
                new Segment(base, base.plusHours(2)),
                new Segment(base.plusHours(3), base.plusHours(1)) // invalid: arrives before it departs
        ));
        assertTrue(filter.filter(flight));
    }

    @Test
    void flightWithNoSegments_isNotExcluded() {
        Flight flight = new Flight(Collections.emptyList());
        assertFalse(filter.filter(flight));
    }
}