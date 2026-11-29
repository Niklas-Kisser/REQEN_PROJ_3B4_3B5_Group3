package org.example;

public class ChargePoint {

    private final int chargePointID;
    private String name;
    private final Station station;
    private ChargingMode chargingMode;
    private OperatingStatus operatingStatus;

    public ChargePoint(int chargePointID, String name,
                       Station station) {
        this.chargePointID = chargePointID;
        this.name = name;
        this.station = station;
        this.operatingStatus = OperatingStatus.AVAILABLE;
    }

    public int getChargePointID() {
        return chargePointID;
    }

    public String getName() {
        return name;
    }

    public Station getStation() {
        return station;
    }

    public ChargingMode getChargingMode() {
        return chargingMode;
    }

    public OperatingStatus getOperatingStatus() {
        return operatingStatus;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setChargingMode(ChargingMode chargingMode) {
        this.chargingMode = chargingMode;
    }
}