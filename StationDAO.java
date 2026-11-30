package com.metro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.metro.model.Station;
import com.metro.util.DBConnection;

public class StationDAO {

    public List<Station> getAllStations() {

        List<Station> stations = new ArrayList<Station>();

        String sql = "SELECT STATION_ID, STATION_NAME, "
                   + "IS_INTERCHANGE FROM METRO_STATION "
                   + "ORDER BY STATION_ID";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Station station = new Station();

                station.setStationId(rs.getInt("STATION_ID"));
                station.setStationName(rs.getString("STATION_NAME"));
                station.setIsInterchange(rs.getString("IS_INTERCHANGE"));

                stations.add(station);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return stations;
    }

    public static void main(String[] args) {

        StationDAO dao = new StationDAO();

        List<Station> stations = dao.getAllStations();

        System.out.println("===== HYDERABAD METRO STATIONS =====");

        for (Station station : stations) {
            System.out.println(station);
        }

        System.out.println("Total Stations: " + stations.size());
    }
}
