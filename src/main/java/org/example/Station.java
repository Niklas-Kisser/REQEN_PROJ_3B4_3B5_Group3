package org.example;

public class Station {

    private final int stationID;
    private String name;
    private Location location;

    public Station(int stationID, String name) {
        this.stationID = stationID;
        this.name = name;
    }

    public int getStationID() {
        return stationID;
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {
        return location;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}