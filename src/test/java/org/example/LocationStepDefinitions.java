package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LocationStepDefinitions {

    private final LocationManager locationManager =
            new LocationManager();

    private boolean creationSuccessful;
    private boolean updateSuccessful;
    private boolean deletionSuccessful;

    private List<Location> viewedLocations;

    // O-1.1a: Add Location

    @Given("no Locations exist")
    public void noLocationsExist() {
        assertThat(locationManager.getLocations()).isEmpty();
    }

    @Given("a Location named {string} with address {string} exists")
    public void locationExists(String name, String address) {
        assertThat(locationManager.createLocation(name, address))
                .isTrue();
    }

    @When("the Owner creates a Location named {string} with address {string}")
    public void ownerCreatesLocation(String name, String address) {
        creationSuccessful =
                locationManager.createLocation(name, address);
    }

    @Then("the Location is created")
    public void locationIsCreated() {
        assertThat(creationSuccessful).isTrue();
    }

    @Then("the Location creation is rejected")
    public void locationCreationIsRejected() {
        assertThat(creationSuccessful).isFalse();
    }

    @And("exactly {int} Location(s) exist(s)")
    public void locationCount(int expectedCount) {
        assertThat(locationManager.getLocations())
                .hasSize(expectedCount);
    }

    // O-1.1b: View Locations

    @When("the Owner views all Locations")
    public void ownerViewsLocations() {
        viewedLocations = locationManager.getLocations();
    }

    @Then("{int} Locations are displayed")
    public void locationsAreDisplayed(int expectedCount) {
        assertThat(viewedLocations).hasSize(expectedCount);
    }

    @And("the Location {string} is displayed")
    public void locationIsDisplayed(String name) {
        assertThat(viewedLocations)
                .extracting(Location::getName)
                .contains(name);
    }

    // O-1.1c: Edit Location

    @When("the Owner edits the Location {string} to {string} with address {string}")
    public void ownerEditsLocation(
            String name, String newName, String newAddress) {

        updateSuccessful = locationManager.updateLocation(
                name, newName, newAddress);
    }

    @Then("the Location update is successful")
    public void locationUpdateIsSuccessful() {
        assertThat(updateSuccessful).isTrue();
    }

    @And("the Location {string} has address {string}")
    public void locationHasAddress(String name, String address) {
        Location location = locationManager.getLocation(name);

        assertThat(location).isNotNull();
        assertThat(location.getAddress()).isEqualTo(address);
    }

    @Then("the Location update is rejected")
    public void locationUpdateIsRejected() {
        assertThat(updateSuccessful).isFalse();
    }

    // O-1.1d: Delete Location

    @When("the Owner deletes the Location {string}")
    public void ownerDeletesLocation(String name) {
        deletionSuccessful =
                locationManager.deleteLocation(name);
    }

    @Then("the Location deletion is successful")
    public void locationDeletionIsSuccessful() {
        assertThat(deletionSuccessful).isTrue();
    }

    @Then("the Location deletion is rejected")
    public void locationDeletionIsRejected() {
        assertThat(deletionSuccessful).isFalse();
    }
}