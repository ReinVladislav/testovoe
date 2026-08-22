package com.gridnine.testing;

import java.util.ArrayList;
import java.util.List;

public class FlightFilteringService {

    public List<Flight> applyFilter(List<Flight> flights, FlightFilter filter) {
        List<Flight> result = new ArrayList<>();
        for (Flight flight : flights) {
            if (filter.filter(flight)) {
                result.add(flight);
            }
        }
        return result;
    }

    public List<Flight> applyFilters(List<Flight> flights, List<FlightFilter> filters) {
        List<Flight> result = flights;
        for (FlightFilter filter : filters) {
            result = applyFilter(result, filter);
        }
        return result;
    }

}
