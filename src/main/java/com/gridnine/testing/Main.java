package com.gridnine.testing;

import java.time.Duration;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Flight> testFlights = FlightBuilder.createFlights();
        FlightFilteringService filteringService = new FlightFilteringService();

        DepartureBeforeNowFilter departureBeforeNowFilter = new DepartureBeforeNowFilter();
        ArrivalBeforeDepartureFilter arrivalBeforeDepartureFilter = new ArrivalBeforeDepartureFilter();
        GroundTimeExceedsFilter groundTimeExceedsFilter = new GroundTimeExceedsFilter(Duration.ofHours(2));
        List<FlightFilter> allFilters = List.of(departureBeforeNowFilter, arrivalBeforeDepartureFilter, groundTimeExceedsFilter);

        System.out.println("departureBeforeNowFilter: " + filteringService.applyFilter(testFlights, departureBeforeNowFilter));
        System.out.println("arrivalBeforeDepartureFilter: " + filteringService.applyFilter(testFlights, arrivalBeforeDepartureFilter));
        System.out.println("groundTimeExceedsFilter: " + filteringService.applyFilter(testFlights, groundTimeExceedsFilter));
        System.out.println("allFilters: " + filteringService.applyFilters(testFlights, allFilters));
    }

}