package com.gridnine.testing;

import java.time.Duration;
import java.util.List;
import java.util.Objects;

public class GroundTimeExceedsFilter implements FlightFilter {

    private final Duration maxGroundTime;

    public GroundTimeExceedsFilter(Duration maxGroundTime) {
        this.maxGroundTime = Objects.requireNonNull(maxGroundTime);
    }

    @Override
    public boolean filter(Flight flight) {
        Duration durationOneEarth = Duration.ZERO;
        List<Segment> segments = flight.getSegments();

        for (int i=0; i < segments.size()-1; i++) {
            durationOneEarth = durationOneEarth.plus(
                    Duration.between(segments.get(i).getArrivalDate(), segments.get(i+1).getDepartureDate())
            );
        }

        return durationOneEarth.compareTo(maxGroundTime) > 0;
    }
}
