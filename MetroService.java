package com.metro.service;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import com.metro.dao.RouteDAO;
import com.metro.dao.StationDAO;
import com.metro.model.Route;
import com.metro.model.Station;

public class MetroService {

    private StationDAO stationDAO = new StationDAO();

    private RouteDAO routeDAO = new RouteDAO();

    // Find the shortest route using BFS
    public List<Station> findShortestRoute(
            int sourceId, int destinationId) {

        List<Station> stations = stationDAO.getAllStations();

        List<Route> routes = routeDAO.getAllRoutes();

        Queue<Integer> queue = new LinkedList<Integer>();

        boolean[] visited = new boolean[1000];

        int[] parent = new int[1000];

        for (int i = 0; i < parent.length; i++) {
            parent[i] = -1;
        }

        queue.add(sourceId);

        visited[sourceId] = true;

        while (!queue.isEmpty()) {

            int current = queue.poll();

            if (current == destinationId) {
                break;
            }

            for (Route route : routes) {

                if (route.getSourceId() == current) {

                    int next = route.getDestinationId();

                    if (!visited[next]) {

                        visited[next] = true;

                        parent[next] = current;

                        queue.add(next);
                    }
                }
            }
        }

        List<Station> path = new ArrayList<Station>();

        if (sourceId != destinationId
                && !visited[destinationId]) {

            return path;
        }

        List<Integer> stationIds = new ArrayList<Integer>();

        int current = destinationId;

        while (current != -1) {

            stationIds.add(0, current);

            if (current == sourceId) {
                break;
            }

            current = parent[current];
        }

        for (Integer id : stationIds) {

            for (Station station : stations) {

                if (station.getStationId() == id) {

                    path.add(station);

                    break;
                }
            }
        }

        return path;
    }

    // Calculate total journey distance
    public double calculateTotalDistance(List<Station> path) {

        double totalDistance = 0.0;

        List<Route> routes = routeDAO.getAllRoutes();

        for (int i = 0; i < path.size() - 1; i++) {

            int sourceId = path.get(i).getStationId();

            int destinationId = path.get(i + 1).getStationId();

            for (Route route : routes) {

                if (route.getSourceId() == sourceId
                        && route.getDestinationId() == destinationId) {

                    totalDistance += route.getDistanceKm();

                    break;
                }
            }
        }

        return totalDistance;
    }

    // Calculate estimated journey time
    public int calculateTotalTravelTime(List<Station> path) {

        int totalTravelTime = 0;

        List<Route> routes = routeDAO.getAllRoutes();

        for (int i = 0; i < path.size() - 1; i++) {

            int sourceId = path.get(i).getStationId();

            int destinationId = path.get(i + 1).getStationId();

            for (Route route : routes) {

                if (route.getSourceId() == sourceId
                        && route.getDestinationId() == destinationId) {

                    totalTravelTime += route.getTravelTimeMin();

                    break;
                }
            }
        }

        return totalTravelTime;
    }

    // Calculate number of connections
    public int calculateConnections(List<Station> path) {

        if (path == null || path.isEmpty()) {
            return 0;
        }

        return path.size() - 1;
    }

    // Calculate estimated metro fare
    public int calculateFare(double totalDistance) {

        if (totalDistance <= 2) {
            return 10;
        }
        else if (totalDistance <= 5) {
            return 15;
        }
        else if (totalDistance <= 10) {
            return 25;
        }
        else if (totalDistance <= 15) {
            return 30;
        }
        else {
            return 40;
        }
    }

}
