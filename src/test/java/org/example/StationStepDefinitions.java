package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class StationStepDefinitions {

    private final LocationManager locationManager =
            new LocationManager();

    private final StationManager stationManager =
            new StationManager(locationManager);

    private boolean creationSuccessful;
    private boolean assignmentSuccessful;
    private boolean updateSuccessful;
    private boolean deletionSuccessful;

    private List<Station> viewedStations;

    // O-1.2a: Add Station

    @Given("a Station named {string} exists")
    public void stationExists(String name) {
        assertThat(stationManager.createStation(name)).isTrue();
    }

    @When("the Owner creates a Station named {string}")
    public void ownerCreatesStation(String name) {
        creationSuccessful = stationManager.createStation(name);
    }

    @Then("the Station is created")
    public void stationIsCreated() {
        assertThat(creationSuccessful).isTrue();
    }

    @Then("the Station creation is rejected")
    public void stationCreationIsRejected() {
        assertThat(creationSuccessful).isFalse();
    }

    @And("exactly {int} Station(s) exist(s)")
    public void stationCount(int count) {
        assertThat(stationManager.getStations()).hasSize(count);
    }

    // O-1.2b: Assign Station to Location

    @Given("a Station Location named {string} exists")
    public void stationLocationExists(String name) {
        assertThat(locationManager.createLocation(
                name, "Example address")).isTrue();
    }

    @When("the Owner assigns the Station {string} to the Location {string}")
    public void ownerAssignsStation(String stationName,
                                    String locationName) {
        assignmentSuccessful = stationManager.assignStationToLocation(
                stationName, locationName);
    }

    @Then("the Station assignment is successful")
    public void stationAssignmentIsSuccessful() {
        assertThat(assignmentSuccessful).isTrue();
    }

    @Then("the Station assignment is rejected")
    public void stationAssignmentIsRejected() {
        assertThat(assignmentSuccessful).isFalse();
    }

    @And("the Station {string} belongs to the Location {string}")
    public void stationBelongsToLocation(
            String stationName, String locationName) {

        Station station = stationManager.getStation(stationName);

        assertThat(station).isNotNull();
        assertThat(station.getLocation())
                .isSameAs(locationManager.getLocation(locationName));
    }

    // O-1.2c: View Stations of Location

    @Given("a Station named {string} exists at {string}")
    public void stationExistsAtLocation(
            String stationName, String locationName) {

        assertThat(stationManager.createStation(stationName))
                .isTrue();

        assertThat(stationManager.assignStationToLocation(
                stationName, locationName)).isTrue();
    }

    @When("the Owner views the Stations of {string}")
    public void ownerViewsStations(String locationName) {
        viewedStations =
                stationManager.getStationsOfLocation(locationName);
    }

    @Then("{int} Stations are displayed")
    public void stationsAreDisplayed(int count) {
        assertThat(viewedStations).hasSize(count);
    }

    // O-1.2d: Edit Station

    @When("the Owner renames the Station {string} to {string}")
    public void ownerRenamesStation(String name, String newName) {
        updateSuccessful =
                stationManager.updateStation(name, newName);
    }

    @Then("the Station update is successful")
    public void stationUpdateIsSuccessful() {
        assertThat(updateSuccessful).isTrue();
    }

    @Then("the Station update is rejected")
    public void stationUpdateIsRejected() {
        assertThat(updateSuccessful).isFalse();
    }

    @And("a Station named {string} is registered")
    public void stationIsRegistered(String name) {
        assertThat(stationManager.getStation(name)).isNotNull();
    }

    // O-1.2e: Delete Station

    @When("the Owner deletes the Station {string}")
    public void ownerDeletesStation(String name) {
        deletionSuccessful = stationManager.deleteStation(name);
    }

    @Then("the Station deletion is successful")
    public void stationDeletionIsSuccessful() {
        assertThat(deletionSuccessful).isTrue();
    }

    @Then("the Station deletion is rejected")
    public void stationDeletionIsRejected() {
        assertThat(deletionSuccessful).isFalse();
    }

    // Example network with ten Stations

    @Given("the following Station Locations exist:")
    public void stationLocationsExist(
            List<Map<String, String>> locations) {

        for (Map<String, String> location : locations) {
            assertThat(locationManager.createLocation(
                    location.get("name"),
                    location.get("address"))).isTrue();
        }
    }

    @When("the Owner creates and assigns the following Stations:")
    public void ownerCreatesAndAssignsStations(
            List<Map<String, String>> stations) {

        for (Map<String, String> station : stations) {
            assertThat(stationManager.createStation(
                    station.get("name"))).isTrue();

            assertThat(stationManager.assignStationToLocation(
                    station.get("name"),
                    station.get("location"))).isTrue();
        }
    }

    @And("all Stations are assigned to a Location")
    public void allStationsAreAssigned() {
        assertThat(stationManager.getStations())
                .allSatisfy(station ->
                        assertThat(station.getLocation()).isNotNull());
    }
}