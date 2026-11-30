package com.metro.model;

public class Station {

    private int stationId;
    private String stationName;
    private String isInterchange;

    public Station() {
    }

    public Station(int stationId, String stationName,
                   String isInterchange) {
        this.stationId = stationId;
        this.stationName = stationName;
        this.isInterchange = isInterchange;
    }

    public int getStationId() {
        return stationId;
    }

    public void setStationId(int stationId) {
        this.stationId = stationId;
    }

    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    public String getIsInterchange() {
        return isInterchange;
    }

    public void setIsInterchange(String isInterchange) {
        this.isInterchange = isInterchange;
    }

    @Override
    public String toString() {
        return "Station ID: " + stationId
                + ", Station Name: " + stationName
                + ", Interchange: " + isInterchange;
    }
}
