package com.metro.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.metro.model.Station;
import com.metro.service.MetroService;

@WebServlet("/findRoute")
public class RouteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MetroService metroService = new MetroService();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json;charset=UTF-8");

        PrintWriter out = response.getWriter();

        try {

            int sourceId = Integer.parseInt(
                    request.getParameter("source"));

            int destinationId = Integer.parseInt(
                    request.getParameter("destination"));

            // Find shortest route
            List<Station> route =
                    metroService.findShortestRoute(
                            sourceId, destinationId);

            // Check whether route exists
            if (route.isEmpty()) {

                response.setStatus(HttpServletResponse.SC_NOT_FOUND);

                out.print("{\"error\":\"Route not found\"}");

                return;
            }

            // Calculate journey details
            double totalDistance =
                    metroService.calculateTotalDistance(route);

            int totalTravelTime =
                    metroService.calculateTotalTravelTime(route);

            int connections =
                    metroService.calculateConnections(route);
            int fare = metroService.calculateFare(totalDistance);

            // Prepare JSON response
            out.print("{");

            // Route stations
            out.print("\"stations\":[");

            for (int i = 0; i < route.size(); i++) {

                Station station = route.get(i);

                out.print("{");

                out.print("\"stationId\":"
                        + station.getStationId() + ",");

                out.print("\"stationName\":\""
                        + escapeJson(station.getStationName()) + "\"");

                out.print("}");

                if (i < route.size() - 1) {
                    out.print(",");
                }
            }

            out.print("],");

            // Journey information
            out.print("\"totalDistance\":"
                    + totalDistance + ",");

            out.print("\"totalTravelTime\":"
                    + totalTravelTime + ",");

            out.print("\"connections\":"
                    + connections + ",");

            out.print("\"fare\":"
                    + fare);
            
            out.print("}");

        } catch (NumberFormatException e) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            out.print("{\"error\":\"Invalid station ID\"}");

        } catch (Exception e) {

            e.printStackTrace();

            response.setStatus(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            out.print("{\"error\":\"Something went wrong. Please try again later.\"}");
        }
    }

    // Escape special characters in JSON strings
    private String escapeJson(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r");
    }
}
