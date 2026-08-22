package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GroundTimeExceedsFilterTest {

    private final FlightFilter filter = new GroundTimeExceedsFilter(Duration.ofHours(2));

    @Test
    void singleSegmentFlight_isNotExcluded() {
        LocalDateTime base = LocalDateTime.now().plusDays(1);
        Flight flight = new Flight(List.of(
                new Segment(base, base.plusHours(2))
        ));
        assertFalse(filter.filter(flight));
    }

    @Test
    void groundTimeExactlyAtThreshold_isNotExcluded() {
        LocalDateTime base = LocalDateTime.now().plusDays(1);
        Flight flight = new Flight(List.of(
                new Segment(base, base.plusHours(2)),
                new Segment(base.plusHours(4), base.plusHours(5)) // 2h on the ground
        ));
        assertFalse(filter.filter(flight));
    }

    @Test
    void groundTimeOverThreshold_isExcluded() {
        LocalDateTime base = LocalDateTime.now().plusDays(1);
        Flight flight = new Flight(List.of(
                new Segment(base, base.plusHours(2)),
                new Segment(base.plusHours(4).plusMinutes(1), base.plusHours(5)) // 2h01m on the ground
        ));
        assertTrue(filter.filter(flight));
    }

    @Test
    void totalGroundTimeAcrossMultipleLegs_isSummed() {
        LocalDateTime base = LocalDateTime.now().plusDays(1);
        Flight flight = new Flight(List.of(
                new Segment(base, base.plusHours(1)),
                new Segment(base.plusHours(2).plusMinutes(30), base.plusHours(3)), // 1.5h ground
                new Segment(base.plusHours(4).plusMinutes(30), base.plusHours(5))  // 1.5h ground
        ));
        assertTrue(filter.filter(flight));
    }

    @Test
    void flightWithNoSegments_isNotExcluded() {
        Flight flight = new Flight(List.of());
        assertFalse(filter.filter(flight));
    }
}