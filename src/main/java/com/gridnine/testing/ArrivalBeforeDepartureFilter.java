package com.gridnine.testing;

public class ArrivalBeforeDepartureFilter implements FlightFilter {

    @Override
    public boolean filter(Flight flight) {
        return flight.getSegments().stream()
                .anyMatch(s -> s.getArrivalDate().isBefore(s.getDepartureDate()));
    }
}
