package com.metro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.metro.model.MetroLine;
import com.metro.util.DBConnection;

public class MetroLineDAO {

    public List<MetroLine> getAllMetroLines() {

        List<MetroLine> lines = new ArrayList<>();

        String sql = "SELECT LINE_ID, LINE_NAME, "
                   + "START_STATION, END_STATION "
                   + "FROM METRO_LINE "
                   + "ORDER BY LINE_ID";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                MetroLine line = new MetroLine();

                line.setLineId(rs.getInt("LINE_ID"));
                line.setLineName(rs.getString("LINE_NAME"));
                line.setStartStation(rs.getString("START_STATION"));
                line.setEndStation(rs.getString("END_STATION"));

                lines.add(line);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return lines;
    }
}
