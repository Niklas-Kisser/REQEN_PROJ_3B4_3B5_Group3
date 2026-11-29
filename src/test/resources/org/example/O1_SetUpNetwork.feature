Feature: Epic O-1 - Set up the network

  @O-1.1a
  Scenario: Add a Location
    Given no Locations exist
    When the Owner creates a Location named "Vienna Central" with address "Hauptbahnhof 1, Vienna"
    Then the Location is created
    And exactly 1 Location exists

  @O-1.1a
  Scenario: Reject a duplicate Location
    Given a Location named "Vienna Central" with address "Hauptbahnhof 1, Vienna" exists
    When the Owner creates a Location named "Vienna Central" with address "Hauptbahnhof 1, Vienna"
    Then the Location creation is rejected
    And exactly 1 Location exists

  @O-1.1b
  Scenario: View multiple Locations
    Given a Location named "Vienna Central" with address "Hauptbahnhof 1, Vienna" exists
    And a Location named "Graz Central" with address "Europaplatz 1, Graz" exists
    When the Owner views all Locations
    Then 2 Locations are displayed
    And the Location "Vienna Central" is displayed
    And the Location "Graz Central" is displayed

  @O-1.1b
  Scenario: View an empty network
    Given no Locations exist
    When the Owner views all Locations
    Then 0 Locations are displayed

  @O-1.1c
  Scenario: Edit a Location
    Given a Location named "Vienna Central" with address "Hauptbahnhof 1, Vienna" exists
    When the Owner edits the Location "Vienna Central" to "Vienna South" with address "Favoritenstraße 100, Vienna"
    Then the Location update is successful
    And the Location "Vienna South" has address "Favoritenstraße 100, Vienna"

  @O-1.1c
  Scenario: Edit a non-existing Location
    Given no Locations exist
    When the Owner edits the Location "Unknown" to "Vienna South" with address "Favoritenstraße 100, Vienna"
    Then the Location update is rejected

  @O-1.1d
  Scenario: Delete a Location
    Given a Location named "Vienna Central" with address "Hauptbahnhof 1, Vienna" exists
    When the Owner deletes the Location "Vienna Central"
    Then the Location deletion is successful
    And exactly 0 Locations exist

  @O-1.1d
  Scenario: Delete a non-existing Location
    Given no Locations exist
    When the Owner deletes the Location "Unknown"
    Then the Location deletion is rejected

  @O-1.2a
  Scenario: Add a Station
    When the Owner creates a Station named "Vienna Station 1"
    Then the Station is created
    And exactly 1 Station exists

  @O-1.2a
  Scenario: Reject a duplicate Station
    Given a Station named "Vienna Station 1" exists
    When the Owner creates a Station named "Vienna Station 1"
    Then the Station creation is rejected
    And exactly 1 Station exists

  @O-1.2b
  Scenario: Assign a Station to a Location
    Given a Station named "Vienna Station 1" exists
    And a Station Location named "Vienna South" exists
    When the Owner assigns the Station "Vienna Station 1" to the Location "Vienna South"
    Then the Station assignment is successful
    And the Station "Vienna Station 1" belongs to the Location "Vienna South"

  @O-1.2b
  Scenario: Reject assignment to an unknown Location
    Given a Station named "Vienna Station 1" exists
    When the Owner assigns the Station "Vienna Station 1" to the Location "Unknown"
    Then the Station assignment is rejected

  @O-1.2c
  Scenario: View Stations of a Location
    Given a Station Location named "Vienna South" exists
    And a Station named "Vienna Station 1" exists at "Vienna South"
    And a Station named "Vienna Station 2" exists at "Vienna South"
    When the Owner views the Stations of "Vienna South"
    Then 2 Stations are displayed

  @O-1.2c
  Scenario: View a Location without Stations
    Given a Station Location named "Vienna South" exists
    When the Owner views the Stations of "Vienna South"
    Then 0 Stations are displayed

  @O-1.2d
  Scenario: Edit a Station
    Given a Station named "Vienna Station 1" exists
    When the Owner renames the Station "Vienna Station 1" to "Vienna Fast Charge"
    Then the Station update is successful
    And a Station named "Vienna Fast Charge" is registered

  @O-1.2d
  Scenario: Reject a duplicate Station name
    Given a Station named "Vienna Station 1" exists
    And a Station named "Vienna Station 2" exists
    When the Owner renames the Station "Vienna Station 1" to "Vienna Station 2"
    Then the Station update is rejected

  @O-1.2e
  Scenario: Delete a Station
    Given a Station named "Vienna Station 1" exists
    When the Owner deletes the Station "Vienna Station 1"
    Then the Station deletion is successful
    And exactly 0 Stations exist

  @O-1.2e
  Scenario: Delete an unknown Station
    When the Owner deletes the Station "Unknown"
    Then the Station deletion is rejected

  @O-1.2a @O-1.2b
  Scenario: Set up ten Stations
    Given the following Station Locations exist:
      | name          | address                       |
      | Vienna South  | Favoritenstraße 100, Vienna   |
      | Graz Central  | Europaplatz 1, Graz           |
      | Linz Central  | Bahnhofplatz 1, Linz          |
      | Salzburg West | Innsbrucker Bundesstraße 1    |
      | Innsbruck     | Südtiroler Platz 1, Innsbruck |
    When the Owner creates and assigns the following Stations:
      | name                | location      |
      | Vienna Station 1    | Vienna South  |
      | Vienna Station 2    | Vienna South  |
      | Graz Station 1      | Graz Central  |
      | Graz Station 2      | Graz Central  |
      | Linz Station 1      | Linz Central  |
      | Linz Station 2      | Linz Central  |
      | Salzburg Station 1  | Salzburg West |
      | Salzburg Station 2  | Salzburg West |
      | Innsbruck Station 1 | Innsbruck     |
      | Innsbruck Station 2 | Innsbruck     |
    Then exactly 10 Stations exist
    And all Stations are assigned to a Location

  @O-1.3a
  Scenario: Add a Charge Point to a Station
    Given a Charge Point Station named "Vienna Station 1" exists
    When the Owner adds a Charge Point named "CP-01" to "Vienna Station 1"
    Then the Charge Point is created
    And the Station "Vienna Station 1" has 1 Charge Point

  @O-1.3a
  Scenario: Reject a Charge Point for an unknown Station
    When the Owner adds a Charge Point named "CP-01" to "Unknown"
    Then the Charge Point creation is rejected

  @O-1.3b
  Scenario Outline: Assign a Charging Mode
    Given a Charge Point named "CP-01" exists at "Vienna Station 1"
    When the Owner assigns Charging Mode "<mode>" to "CP-01"
    Then the Charge Point "CP-01" has Charging Mode "<mode>"

    Examples:
      | mode |
      | AC   |
      | DC   |

  @O-1.3c
  Scenario: Initial Operating Status
    Given a Charge Point Station named "Vienna Station 1" exists
    When the Owner adds a Charge Point named "CP-01" to "Vienna Station 1"
    Then the Charge Point "CP-01" has Operating Status "Available"

  @O-1.3d
  Scenario: View Charge Points of a Station
    Given a Charge Point named "CP-01" exists at "Vienna Station 1"
    And a Charge Point named "CP-02" exists at "Vienna Station 1"
    And the Charge Point "CP-01" has been assigned Charging Mode "AC"
    And the Charge Point "CP-02" has been assigned Charging Mode "DC"
    When the Owner views the Charge Points of "Vienna Station 1"
    Then 2 Charge Points are displayed
    And the displayed Charge Point "CP-01" has Charging Mode "AC" and Operating Status "Available"
    And the displayed Charge Point "CP-02" has Charging Mode "DC" and Operating Status "Available"

  @O-1.3e
  Scenario: Edit a Charge Point
    Given a Charge Point named "CP-01" exists at "Vienna Station 1"
    When the Owner renames the Charge Point "CP-01" to "CP-02"
    Then the Charge Point update is successful
    And the Charge Point "CP-02" is registered

  @O-1.3e
  Scenario: Edit an unknown Charge Point
    When the Owner renames the Charge Point "Unknown" to "CP-02"
    Then the Charge Point update is rejected

  @O-1.3f
  Scenario: Delete a Charge Point
    Given a Charge Point named "CP-01" exists at "Vienna Station 1"
    When the Owner deletes the Charge Point "CP-01"
    Then the Charge Point deletion is successful
    And the Station "Vienna Station 1" has 0 Charge Points

  @O-1.3f
  Scenario: Delete an unknown Charge Point
    When the Owner deletes the Charge Point "Unknown"
    Then the Charge Point deletion is rejected

  @O-1.3a @O-1.3b @O-1.3c
  Scenario: Set up Charge Points for ten Stations
    Given the following Charge Point Stations exist:
      | station             |
      | Vienna Station 1    |
      | Vienna Station 2    |
      | Graz Station 1      |
      | Graz Station 2      |
      | Linz Station 1      |
      | Linz Station 2      |
      | Salzburg Station 1  |
      | Salzburg Station 2  |
      | Innsbruck Station 1 |
      | Innsbruck Station 2 |
    When the Owner equips the Stations with the following Charge Points:
      | station             | AC | DC |
      | Vienna Station 1    | 2  | 1  |
      | Vienna Station 2    | 1  | 1  |
      | Graz Station 1      | 2  | 2  |
      | Graz Station 2      | 3  | 2  |
      | Linz Station 1      | 1  | 1  |
      | Linz Station 2      | 2  | 1  |
      | Salzburg Station 1  | 2  | 2  |
      | Salzburg Station 2  | 3  | 2  |
      | Innsbruck Station 1 | 1  | 1  |
      | Innsbruck Station 2 | 2  | 1  |
    Then all 10 Stations have between 2 and 5 Charge Points
    And all Charge Points have a Charging Mode
    And all Charge Points have Operating Status "Available"

  @O-1.1d
  Scenario: Reject deletion of a Location with assigned Stations
    Given a network with Location "Vienna South", Station "Vienna Station 1" and Charge Point "CP-01" exists
    When the Owner attempts to remove the network Location "Vienna South"
    Then the network deletion is rejected
    And the Location "Vienna South", Station "Vienna Station 1" and Charge Point "CP-01" remain connected

  @O-1.2e
  Scenario: Reject deletion of a Station with assigned Charge Points
    Given a network with Location "Vienna South", Station "Vienna Station 1" and Charge Point "CP-01" exists
    When the Owner attempts to remove the network Station "Vienna Station 1"
    Then the network deletion is rejected
    And the Location "Vienna South", Station "Vienna Station 1" and Charge Point "CP-01" remain connected

  @O-1.1d @O-1.2e @O-1.3f
  Scenario: Remove a network in the correct order
    Given a network with Location "Vienna South", Station "Vienna Station 1" and Charge Point "CP-01" exists
    When the Owner removes the Charge Point "CP-01", Station "Vienna Station 1" and Location "Vienna South" in that order
    Then the network contains no Locations, Stations or Charge Points

  @O-1.3d
  Scenario: View a Station without Charge Points
    Given a Charge Point Station named "Vienna Station 1" exists
    When the Owner views the Charge Points of "Vienna Station 1"
    Then 0 Charge Points are displayed