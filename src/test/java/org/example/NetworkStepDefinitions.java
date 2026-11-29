package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import static org.assertj.core.api.Assertions.assertThat;

public class NetworkStepDefinitions {

    private final LocationManager locationManager =
            new LocationManager();

    private final StationManager stationManager =
            new StationManager(locationManager);

    private final ChargePointManager chargePointManager =
            new ChargePointManager(stationManager);

    private boolean deletionSuccessful;

    @Given("a network with Location {string}, Station {string} and Charge Point {string} exists")
    public void networkExists(
            String location, String station, String chargePoint) {

        assertThat(locationManager.createLocation(
                location, "Hauptbahnhof 1, Vienna")).isTrue();

        assertThat(stationManager.createStation(station)).isTrue();

        assertThat(stationManager.assignStationToLocation(
                station, location)).isTrue();

        assertThat(chargePointManager.createChargePoint(
                chargePoint, station)).isTrue();

        assertThat(chargePointManager.assignChargingMode(
                chargePoint, ChargingMode.AC)).isTrue();
    }

    @When("the Owner attempts to remove the network Location {string}")
    public void removeNetworkLocation(String location) {
        deletionSuccessful = locationManager.deleteLocation(location);
    }

    @When("the Owner attempts to remove the network Station {string}")
    public void removeNetworkStation(String station) {
        deletionSuccessful = stationManager.deleteStation(station);
    }

    @Then("the network deletion is rejected")
    public void networkDeletionIsRejected() {
        assertThat(deletionSuccessful).isFalse();
    }

    @And("the Location {string}, Station {string} and Charge Point {string} remain connected")
    public void networkRemainsConnected(
            String locationName, String stationName,
            String chargePointName) {

        Location location = locationManager.getLocation(locationName);
        Station station = stationManager.getStation(stationName);

        ChargePoint chargePoint =
                chargePointManager.viewChargePoint(chargePointName);

        assertThat(location).isNotNull();
        assertThat(station).isNotNull();
        assertThat(chargePoint).isNotNull();

        assertThat(station.getLocation()).isSameAs(location);
        assertThat(chargePoint.getStation()).isSameAs(station);

        assertThat(stationManager.getStationsOfLocation(locationName))
                .containsExactly(station);

        assertThat(chargePointManager.getChargePointsOfStation(stationName))
                .containsExactly(chargePoint);
    }

    @When("the Owner removes the Charge Point {string}, Station {string} and Location {string} in that order")
    public void removeNetwork(
            String chargePoint, String station, String location) {

        assertThat(chargePointManager.deleteChargePoint(
                chargePoint)).isTrue();

        assertThat(stationManager.deleteStation(station)).isTrue();

        assertThat(locationManager.deleteLocation(location)).isTrue();
    }

    @Then("the network contains no Locations, Stations or Charge Points")
    public void networkIsEmpty() {
        assertThat(locationManager.getLocations()).isEmpty();
        assertThat(stationManager.getStations()).isEmpty();
        assertThat(chargePointManager.getChargePoints()).isEmpty();
    }
}