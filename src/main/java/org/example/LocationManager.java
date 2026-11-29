package org.example;

import java.util.ArrayList;
import java.util.List;

public class LocationManager {

    private final List<Location> locations = new ArrayList<>();
    private final List<StationManager> stationManagers = new ArrayList<>();

    private int nextLocationID = 1;

    void registerStationManager(StationManager stationManager) {
        stationManagers.add(stationManager);
    }

    public boolean createLocation(String name, String address) {
        if (getLocation(name) != null) {
            return false;
        }

        Location location = new Location(
                nextLocationID, name, address);

        locations.add(location);
        nextLocationID++;

        return true;
    }

    public Location getLocation(String name) {
        for (Location location : locations) {
            if (location.getName().equals(name)) {
                return location;
            }
        }

        return null;
    }

    public List<Location> getLocations() {
        return new ArrayList<>(locations);
    }

    public boolean updateLocation(
            String name, String newName, String newAddress) {

        Location location = getLocation(name);

        if (location == null) {
            return false;
        }

        if (!name.equals(newName)
                && getLocation(newName) != null) {
            return false;
        }

        location.setName(newName);
        location.setAddress(newAddress);

        return true;
    }

    public boolean deleteLocation(String name) {
        Location location = getLocation(name);

        if (location == null) {
            return false;
        }

        // Prevent deletion while Stations are assigned.
        for (StationManager stationManager : stationManagers) {
            if (!stationManager.getStationsOfLocation(name).isEmpty()) {
                return false;
            }
        }

        locations.remove(location);

        return true;
    }
}