package com.metro.model;

public class MetroLine {

    private int lineId;
    private String lineName;
    private String startStation;
    private String endStation;

    public MetroLine() {
    }

    public MetroLine(int lineId, String lineName,
                     String startStation, String endStation) {
        this.lineId = lineId;
        this.lineName = lineName;
        this.startStation = startStation;
        this.endStation = endStation;
    }

    public int getLineId() {
        return lineId;
    }

    public void setLineId(int lineId) {
        this.lineId = lineId;
    }

    public String getLineName() {
        return lineName;
    }

    public void setLineName(String lineName) {
        this.lineName = lineName;
    }

    public String getStartStation() {
        return startStation;
    }

    public void setStartStation(String startStation) {
        this.startStation = startStation;
    }

    public String getEndStation() {
        return endStation;
    }

    public void setEndStation(String endStation) {
        this.endStation = endStation;
    }

    @Override
    public String toString() {
        return "Line ID: " + lineId
                + ", Line Name: " + lineName
                + ", Start Station: " + startStation
                + ", End Station: " + endStation;
    }
}
