package com.metro.service;

import java.util.List;

import com.metro.model.Station;

public class MetroServiceTest {

    public static void main(String[] args) {

        MetroService service = new MetroService();

        // Miyapur = 1, Ameerpet = 11
        List<Station> path =
                service.findShortestRoute(1, 11);

        System.out.println("===== METRO ROUTE =====");

        if (path.isEmpty()) {
            System.out.println("No route found!");
        } else {

            for (Station station : path) {
                System.out.println(station.getStationName());
            }

            System.out.println("Total Stations: " + path.size());
        }
    }
}
