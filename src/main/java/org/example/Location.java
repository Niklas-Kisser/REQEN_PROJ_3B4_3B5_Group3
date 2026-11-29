package org.example;

public class Location {

    private final int locationID;
    private String name;
    private String address;

    public Location(int locationID, String name, String address) {
        this.locationID = locationID;
        this.name = name;
        this.address = address;
    }

    public int getLocationID() {
        return locationID;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}