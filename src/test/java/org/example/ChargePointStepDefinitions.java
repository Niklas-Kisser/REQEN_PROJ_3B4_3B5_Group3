package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import java.util.List;
import java.util.Map;
import java.util.Locale;

import static org.assertj.core.api.Assertions.assertThat;

public class ChargePointStepDefinitions {

    private final LocationManager locationManager =
            new LocationManager();

    private final StationManager stationManager =
            new StationManager(locationManager);

    private final ChargePointManager chargePointManager =
            new ChargePointManager(stationManager);

    private boolean creationSuccessful;
    private boolean updateSuccessful;
    private boolean deletionSuccessful;

    private List<ChargePoint> viewedChargePoints;

    // O-1.3a: Add Charge Point

    @Given("a Charge Point Station named {string} exists")
    public void chargePointStationExists(String name) {
        assertThat(stationManager.createStation(name)).isTrue();
    }

    @When("the Owner adds a Charge Point named {string} to {string}")
    public void ownerAddsChargePoint(String name, String stationName) {
        creationSuccessful = chargePointManager.createChargePoint(
                name, stationName);
    }

    @Then("the Charge Point is created")
    public void chargePointIsCreated() {
        assertThat(creationSuccessful).isTrue();
    }

    @Then("the Charge Point creation is rejected")
    public void chargePointCreationIsRejected() {
        assertThat(creationSuccessful).isFalse();
    }

    @And("the Station {string} has {int} Charge Point(s)")
    public void stationHasChargePoints(String stationName, int count) {
        assertThat(chargePointManager.getChargePointsOfStation(
                stationName)).hasSize(count);
    }

    @Given("a Charge Point named {string} exists at {string}")
    public void chargePointExists(String name, String stationName) {

        if (stationManager.getStation(stationName) == null) {
            assertThat(stationManager.createStation(stationName))
                    .isTrue();
        }

        assertThat(chargePointManager.createChargePoint(
                name, stationName)).isTrue();
    }

    // O-1.3b: Assign Charging Mode

    @When("the Owner assigns Charging Mode {string} to {string}")
    public void ownerAssignsChargingMode(String mode, String name) {
        assertThat(chargePointManager.assignChargingMode(
                name, ChargingMode.valueOf(mode))).isTrue();
    }

    @Then("the Charge Point {string} has Charging Mode {string}")
    public void chargePointHasChargingMode(String name, String mode) {
        ChargePoint chargePoint =
                chargePointManager.viewChargePoint(name);

        assertThat(chargePoint).isNotNull();
        assertThat(chargePoint.getChargingMode())
                .isEqualTo(ChargingMode.valueOf(mode));
    }

    @Given("the Charge Point {string} has been assigned Charging Mode {string}")
    public void chargePointHasAssignedMode(String name, String mode) {
        assertThat(chargePointManager.assignChargingMode(
                name, ChargingMode.valueOf(mode))).isTrue();
    }

    // O-1.3c: Initial Operating Status

    @Then("the Charge Point {string} has Operating Status {string}")
    public void chargePointHasOperatingStatus(String name, String status) {
        ChargePoint chargePoint =
                chargePointManager.viewChargePoint(name);

        assertThat(chargePoint).isNotNull();
        assertThat(chargePoint.getOperatingStatus())
                .isEqualTo(OperatingStatus.valueOf(
                        status.toUpperCase(Locale.ROOT).replace(" ", "_")));
    }

    // O-1.3d: View Charge Points

    @When("the Owner views the Charge Points of {string}")
    public void ownerViewsChargePoints(String stationName) {
        viewedChargePoints =
                chargePointManager.getChargePointsOfStation(stationName);
    }

    @Then("{int} Charge Points are displayed")
    public void chargePointsAreDisplayed(int count) {
        assertThat(viewedChargePoints).hasSize(count);
    }

    @And("the displayed Charge Point {string} has Charging Mode {string} and Operating Status {string}")
    public void displayedChargePointHasData(
            String name, String mode, String status) {

        assertThat(viewedChargePoints)
                .filteredOn(cp -> cp.getName().equals(name))
                .singleElement()
                .satisfies(cp -> {
                    assertThat(cp.getChargingMode())
                            .isEqualTo(ChargingMode.valueOf(mode));

                    assertThat(cp.getOperatingStatus())
                            .isEqualTo(OperatingStatus.valueOf(
                                    status.toUpperCase(Locale.ROOT)
                                            .replace(" ", "_")));
                });
    }

    // O-1.3e: Edit Charge Point

    @When("the Owner renames the Charge Point {string} to {string}")
    public void ownerRenamesChargePoint(String name, String newName) {
        updateSuccessful =
                chargePointManager.editChargePoint(name, newName);
    }

    @Then("the Charge Point update is successful")
    public void chargePointUpdateIsSuccessful() {
        assertThat(updateSuccessful).isTrue();
    }

    @Then("the Charge Point update is rejected")
    public void chargePointUpdateIsRejected() {
        assertThat(updateSuccessful).isFalse();
    }

    @And("the Charge Point {string} is registered")
    public void chargePointIsRegistered(String name) {
        assertThat(chargePointManager.viewChargePoint(name))
                .isNotNull();
    }

    // O-1.3f: Delete Charge Point

    @When("the Owner deletes the Charge Point {string}")
    public void ownerDeletesChargePoint(String name) {
        deletionSuccessful =
                chargePointManager.deleteChargePoint(name);
    }

    @Then("the Charge Point deletion is successful")
    public void chargePointDeletionIsSuccessful() {
        assertThat(deletionSuccessful).isTrue();
    }

    @Then("the Charge Point deletion is rejected")
    public void chargePointDeletionIsRejected() {
        assertThat(deletionSuccessful).isFalse();
    }

    // Example network

    @Given("the following Charge Point Stations exist:")
    public void chargePointStationsExist(
            List<Map<String, String>> stations) {

        for (Map<String, String> station : stations) {
            assertThat(stationManager.createStation(
                    station.get("station"))).isTrue();
        }
    }

    @When("the Owner equips the Stations with the following Charge Points:")
    public void ownerEquipsStations(
            List<Map<String, String>> stations) {

        for (Map<String, String> station : stations) {

            String stationName = station.get("station");

            for (ChargingMode mode : ChargingMode.values()) {

                int count = Integer.parseInt(
                        station.get(mode.name()));

                for (int i = 1; i <= count; i++) {

                    String name = stationName + "-"
                            + mode.name() + "-" + i;

                    assertThat(chargePointManager.createChargePoint(
                            name, stationName)).isTrue();

                    assertThat(chargePointManager.assignChargingMode(
                            name, mode)).isTrue();
                }
            }
        }
    }

    @Then("all {int} Stations have between {int} and {int} Charge Points")
    public void allStationsHaveChargePoints(
            int count, int minimum, int maximum) {

        assertThat(stationManager.getStations()).hasSize(count);

        for (Station station : stationManager.getStations()) {
            assertThat(chargePointManager.getChargePointsOfStation(
                    station.getName()).size())
                    .isBetween(minimum, maximum);
        }
    }

    @And("all Charge Points have a Charging Mode")
    public void allChargePointsHaveChargingMode() {
        assertThat(chargePointManager.getChargePoints())
                .allSatisfy(cp ->
                        assertThat(cp.getChargingMode()).isNotNull());
    }

    @And("all Charge Points have Operating Status {string}")
    public void allChargePointsHaveOperatingStatus(String status) {
        assertThat(chargePointManager.getChargePoints())
                .allSatisfy(cp ->
                        assertThat(cp.getOperatingStatus())
                                .isEqualTo(OperatingStatus.valueOf(
                                        status.toUpperCase(Locale.ROOT)
                                                .replace(" ", "_"))));
    }
}