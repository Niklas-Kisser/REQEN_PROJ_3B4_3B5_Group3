package org.example;

import java.util.ArrayList;
import java.util.List;

public class ChargePointManager {

    private final List<ChargePoint> chargePoints =
            new ArrayList<>();

    private final StationManager stationManager;

    private int nextChargePointID = 1;

    public ChargePointManager(StationManager stationManager) {
        this.stationManager = stationManager;
        stationManager.registerChargePointManager(this);
    }

    public boolean createChargePoint(String name, String stationName) {

        Station station = stationManager.getStation(stationName);

        if (station == null || viewChargePoint(name) != null) {
            return false;
        }

        ChargePoint chargePoint = new ChargePoint(
                nextChargePointID, name, station);

        chargePoints.add(chargePoint);
        nextChargePointID++;

        return true;
    }

    public ChargePoint viewChargePoint(String name) {

        for (ChargePoint chargePoint : chargePoints) {
            if (chargePoint.getName().equals(name)) {
                return chargePoint;
            }
        }

        return null;
    }

    public List<ChargePoint> getChargePoints() {
        return new ArrayList<>(chargePoints);
    }

    public List<ChargePoint> getChargePointsOfStation(
            String stationName) {

        List<ChargePoint> result = new ArrayList<>();

        Station station = stationManager.getStation(stationName);

        if (station == null) {
            return result;
        }

        for (ChargePoint chargePoint : chargePoints) {
            if (chargePoint.getStation() == station) {
                result.add(chargePoint);
            }
        }

        return result;
    }

    public boolean assignChargingMode(
            String name, ChargingMode chargingMode) {

        ChargePoint chargePoint = viewChargePoint(name);

        if (chargePoint == null || chargingMode == null) {
            return false;
        }

        chargePoint.setChargingMode(chargingMode);

        return true;
    }

    public boolean editChargePoint(String name, String newName) {

        ChargePoint chargePoint = viewChargePoint(name);

        if (chargePoint == null) {
            return false;
        }

        if (!name.equals(newName)
                && viewChargePoint(newName) != null) {
            return false;
        }

        chargePoint.setName(newName);

        return true;
    }

    public boolean deleteChargePoint(String name) {

        ChargePoint chargePoint = viewChargePoint(name);

        if (chargePoint == null) {
            return false;
        }

        chargePoints.remove(chargePoint);

        return true;
    }
}