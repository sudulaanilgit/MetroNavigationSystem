package com.metro.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.metro.dao.StationDAO;
import com.metro.model.Station;

@WebServlet("/stations")
public class StationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private StationDAO stationDAO = new StationDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        List<Station> stations = stationDAO.getAllStations();

        PrintWriter out = response.getWriter();

        out.print("[");

        for (int i = 0; i < stations.size(); i++) {

            Station station = stations.get(i);

            out.print("{");

            out.print("\"stationId\":\""
                    + station.getStationId() + "\",");

            out.print("\"stationName\":\""
                    + escapeJson(station.getStationName()) + "\"");

            out.print("}");

            if (i < stations.size() - 1) {
                out.print(",");
            }
        }

        out.print("]");

        out.flush();
    }

    // Method to handle special characters in JSON strings
    private String escapeJson(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r")
                    .replace("\t", "\\t");
    }
}
