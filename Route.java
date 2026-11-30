package com.metro.model;

public class Route {

    private int routeId;
    private int sourceId;
    private int destinationId;
    private int lineId;
    private double distanceKm;
    private int travelTimeMin;

    public Route() {
    }

    public Route(int routeId, int sourceId,
                 int destinationId, int lineId,
                 double distanceKm, int travelTimeMin) {

        this.routeId = routeId;
        this.sourceId = sourceId;
        this.destinationId = destinationId;
        this.lineId = lineId;
        this.distanceKm = distanceKm;
        this.travelTimeMin = travelTimeMin;
    }

    public int getRouteId() {
        return routeId;
    }

    public void setRouteId(int routeId) {
        this.routeId = routeId;
    }

    public int getSourceId() {
        return sourceId;
    }

    public void setSourceId(int sourceId) {
        this.sourceId = sourceId;
    }

    public int getDestinationId() {
        return destinationId;
    }

    public void setDestinationId(int destinationId) {
        this.destinationId = destinationId;
    }

    public int getLineId() {
        return lineId;
    }

    public void setLineId(int lineId) {
        this.lineId = lineId;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public int getTravelTimeMin() {
        return travelTimeMin;
    }

    public void setTravelTimeMin(int travelTimeMin) {
        this.travelTimeMin = travelTimeMin;
    }

    @Override
    public String toString() {
        return "Route ID: " + routeId
                + ", Source ID: " + sourceId
                + ", Destination ID: " + destinationId
                + ", Line ID: " + lineId
                + ", Distance: " + distanceKm
                + ", Travel Time: " + travelTimeMin;
    }
}
