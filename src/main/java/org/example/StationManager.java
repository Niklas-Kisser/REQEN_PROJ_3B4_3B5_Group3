package org.example;

import java.util.ArrayList;
import java.util.List;

public class StationManager {

    private final List<Station> stations = new ArrayList<>();
    private final LocationManager locationManager;
    private final List<ChargePointManager> chargePointManagers =
            new ArrayList<>();

    private int nextStationID = 1;

    public StationManager(LocationManager locationManager) {
        this.locationManager = locationManager;
        locationManager.registerStationManager(this);
    }

    void registerChargePointManager(ChargePointManager chargePointManager) {
        chargePointManagers.add(chargePointManager);
    }

    public boolean createStation(String name) {
        if (getStation(name) != null) {
            return false;
        }

        Station station = new Station(nextStationID, name);
        stations.add(station);
        nextStationID++;

        return true;
    }

    public Station getStation(String name) {
        for (Station station : stations) {
            if (station.getName().equals(name)) {
                return station;
            }
        }

        return null;
    }

    public List<Station> getStations() {
        return new ArrayList<>(stations);
    }

    public boolean assignStationToLocation(
            String stationName, String locationName) {

        Station station = getStation(stationName);
        Location location = locationManager.getLocation(locationName);

        if (station == null || location == null) {
            return false;
        }

        station.setLocation(location);

        return true;
    }

    public List<Station> getStationsOfLocation(String locationName) {

        List<Station> result = new ArrayList<>();
        Location location = locationManager.getLocation(locationName);

        if (location == null) {
            return result;
        }

        for (Station station : stations) {
            if (station.getLocation() == location) {
                result.add(station);
            }
        }

        return result;
    }

    public boolean updateStation(String name, String newName) {
        Station station = getStation(name);

        if (station == null) {
            return false;
        }

        if (!name.equals(newName) && getStation(newName) != null) {
            return false;
        }

        station.setName(newName);

        return true;
    }

    public boolean deleteStation(String name) {
        Station station = getStation(name);

        if (station == null) {
            return false;
        }

        // Prevent deletion while Charge Points are assigned.
        for (ChargePointManager chargePointManager : chargePointManagers) {
            if (!chargePointManager.getChargePointsOfStation(name).isEmpty()) {
                return false;
            }
        }

        stations.remove(station);

        return true;
    }
}