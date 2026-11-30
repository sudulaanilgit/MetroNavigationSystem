package com.metro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.metro.model.Route;
import com.metro.util.DBConnection;

public class RouteDAO {

    // Method to retrieve all metro routes from the database
    public List<Route> getAllRoutes() {

        List<Route> routes = new ArrayList<Route>();

        String sql = "SELECT ROUTE_ID, SOURCE_ID, "
                   + "DESTINATION_ID, LINE_ID, "
                   + "DISTANCE_KM, TRAVEL_TIME_MIN "
                   + "FROM METRO_ROUTE ORDER BY ROUTE_ID";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Route route = new Route();

                route.setRouteId(rs.getInt("ROUTE_ID"));
                route.setSourceId(rs.getInt("SOURCE_ID"));
                route.setDestinationId(rs.getInt("DESTINATION_ID"));
                route.setLineId(rs.getInt("LINE_ID"));

                // Retrieve distance and travel time
                route.setDistanceKm(rs.getDouble("DISTANCE_KM"));
                route.setTravelTimeMin(rs.getInt("TRAVEL_TIME_MIN"));

                routes.add(route);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return routes;
    }

    // Main method to test RouteDAO
    public static void main(String[] args) {

        RouteDAO dao = new RouteDAO();

        List<Route> routes = dao.getAllRoutes();

        System.out.println("===== HYDERABAD METRO ROUTES =====");

        for (Route route : routes) {

            System.out.println(
                "Route ID: " + route.getRouteId()
                + ", Source ID: " + route.getSourceId()
                + ", Destination ID: " + route.getDestinationId()
                + ", Line ID: " + route.getLineId()
                + ", Distance: " + route.getDistanceKm() + " KM"
                + ", Travel Time: " + route.getTravelTimeMin() + " Minutes"
            );
        }

        System.out.println("Total Routes: " + routes.size());
    }
}
