package org.example;

public class EVChargingSystem {

    public static void main(String[] args) {

        CustomerManager customerManager = new CustomerManager();

        // C-1.1a: Register
        System.out.println("Customer Registration");

        customerManager.createCustomer(
                "Anna Miller", "anna@example.com", "Test123!");

        System.out.println("Customer registered: "
                + customerManager.isRegistered("anna@example.com"));

        Customer customer = customerManager.getCustomer("anna@example.com");

        System.out.println("Customer Account created: "
                + (customer.getCustomerAccount() != null));

        // C-1.1b: Initial Account Balance
        System.out.println("Initial account balance: "
                + customer.getCustomerAccount().getBalance() + " EUR");

        // C-1.1a: Duplicate Registration
        customerManager.createCustomer(
                "Anna Miller", "anna@example.com", "Test123!");

        System.out.println("Number of customers with this email: "
                + customerManager.countCustomersByEmail("anna@example.com"));

        // C-1.1c: View Account Data
        System.out.println("\nView Account Data");

        Customer viewedCustomer =
                customerManager.viewCustomer("anna@example.com");

        System.out.println("Name: " + viewedCustomer.getName());
        System.out.println("Email: " + viewedCustomer.getEmail());
        System.out.println("Customer Account ID: "
                + viewedCustomer.getCustomerAccount().getAccountID());

        // C-1.1a: Registration of Multiple Customers
        System.out.println("\nRegistration of multiple customers");

        customerManager.createCustomer(
                "Emir Yılmaz", "emir@example.com", "Test123!");

        customerManager.createCustomer(
                "Alex Rossi", "alex@example.com", "Test123!");

        customerManager.createCustomer(
                "Amara Okafor", "amara@example.com", "Test123!");

        customerManager.createCustomer(
                "Linh Nguyễn", "linh@example.com", "Test123!");

        System.out.println("Number of registered Customers: "
                + customerManager.getCustomers().size());

        for (Customer registeredCustomer : customerManager.getCustomers()) {
            System.out.println(
                    registeredCustomer.getName()
                            + " | " + registeredCustomer.getEmail()
                            + " | Account ID: "
                            + registeredCustomer.getCustomerAccount().getAccountID());
        }

        // C-1.1d: Edit Account Data
        System.out.println("\nEdit Account Data");

        boolean updated = customerManager.updateCustomer(
                "anna@example.com",
                "Anna Novak",
                "anna.novak@example.com");

        System.out.println("Account updated: " + updated);

        Customer updatedCustomer =
                customerManager.viewCustomer("anna.novak@example.com");

        System.out.println("Name: " + updatedCustomer.getName());
        System.out.println("Email: " + updatedCustomer.getEmail());
        System.out.println("Customer Account ID: "
                + updatedCustomer.getCustomerAccount().getAccountID());

        System.out.println("Duplicate email update accepted: "
                + customerManager.updateCustomer(
                "anna.novak@example.com",
                "Anna Novak",
                "alex@example.com"));

        // C-1.1e: Delete Account
        System.out.println("\nDelete Account");

        System.out.println("Account deleted: "
                + customerManager.deleteCustomer("anna.novak@example.com"));

        System.out.println("Customer still registered: "
                + customerManager.isRegistered("anna.novak@example.com"));

        System.out.println("Remaining Customers: "
                + customerManager.getCustomers().size());

        System.out.println("Repeated deletion successful: "
                + customerManager.deleteCustomer("anna.novak@example.com"));


        // Login is out of scope
        /*// C-1.2a: Log in
        System.out.println("\nCustomer Login");

        Customer loggedInCustomer = customerManager.login(
                "emir@example.com", "Test123!");

        System.out.println("Login successful: "
                + (loggedInCustomer != null));

        if (loggedInCustomer != null) {
            System.out.println("Customer Account ID: "
                    + loggedInCustomer.getCustomerAccount().getAccountID());
        }

        System.out.println("Login with incorrect password: "
                + (customerManager.login(
                "emir@example.com", "Wrong123!") != null));

        System.out.println("Login with unknown email: "
                + (customerManager.login(
                "unknown@example.com", "Test123!") != null));
*/
        // O-1.1: Location Management
        System.out.println("\nLocation Management");

        LocationManager locationManager = new LocationManager();

        System.out.println("Location created: "
                + locationManager.createLocation(
                "Vienna Central", "Hauptbahnhof 1, Vienna"));

        locationManager.createLocation(
                "Graz Central", "Europaplatz 1, Graz");

        System.out.println("Duplicate Location accepted: "
                + locationManager.createLocation(
                "Vienna Central", "Hauptbahnhof 1, Vienna"));

        // View Locations
        System.out.println("\nRegistered Locations");

        for (Location location : locationManager.getLocations()) {
            System.out.println(location.getLocationID()
                    + " | " + location.getName()
                    + " | " + location.getAddress());
        }

        // Edit Location
        System.out.println("\nLocation updated: "
                + locationManager.updateLocation(
                "Vienna Central",
                "Vienna South",
                "Favoritenstraße 100, Vienna"));

        Location updatedLocation =
                locationManager.getLocation("Vienna South");

        System.out.println("Updated name: "
                + updatedLocation.getName());

        System.out.println("Updated address: "
                + updatedLocation.getAddress());

        // Delete Location
        System.out.println("Location deleted: "
                + locationManager.deleteLocation("Graz Central"));

        System.out.println("Remaining Locations: "
                + locationManager.getLocations().size());

        // O-1.2: Station Management
        System.out.println("\nStation Management");

        StationManager stationManager =
                new StationManager(locationManager);

        locationManager.createLocation(
                "Graz Central", "Europaplatz 1, Graz");

        locationManager.createLocation(
                "Linz Central", "Bahnhofplatz 1, Linz");

        locationManager.createLocation(
                "Salzburg West", "Innsbrucker Bundesstraße 1");

        locationManager.createLocation(
                "Innsbruck", "Südtiroler Platz 1, Innsbruck");

        // Create Station
        System.out.println("Station created: "
                + stationManager.createStation("Vienna Station 1"));

        // Assign Station to Location
        System.out.println("Station assigned: "
                + stationManager.assignStationToLocation(
                "Vienna Station 1", "Vienna South"));

        System.out.println("Duplicate Station accepted: "
                + stationManager.createStation("Vienna Station 1"));

        // Additional Stations
        String[][] stationData = {
                {"Vienna Station 2", "Vienna South"},
                {"Graz Station 1", "Graz Central"},
                {"Graz Station 2", "Graz Central"},
                {"Linz Station 1", "Linz Central"},
                {"Linz Station 2", "Linz Central"},
                {"Salzburg Station 1", "Salzburg West"},
                {"Salzburg Station 2", "Salzburg West"},
                {"Innsbruck Station 1", "Innsbruck"},
                {"Innsbruck Station 2", "Innsbruck"}
        };

        for (String[] data : stationData) {
            stationManager.createStation(data[0]);
            stationManager.assignStationToLocation(data[0], data[1]);
        }

        // View Stations
        System.out.println("\nRegistered Stations: "
                + stationManager.getStations().size());

        for (Location location : locationManager.getLocations()) {
            System.out.println("\nLocation: " + location.getName());

            for (Station station :
                    stationManager.getStationsOfLocation(location.getName())) {

                System.out.println(station.getStationID()
                        + " | " + station.getName());
            }
        }

        // Edit Station
        System.out.println("\nStation updated: "
                + stationManager.updateStation(
                "Vienna Station 1", "Vienna Fast Charge"));

        System.out.println("Updated Station name: "
                + stationManager.getStation("Vienna Fast Charge").getName());

        // Delete Station
        stationManager.createStation("Temporary Station");

        System.out.println("Station deleted: "
                + stationManager.deleteStation("Temporary Station"));

        System.out.println("Remaining Stations: "
                + stationManager.getStations().size());

        // O-1.3: Charge Point Management
        System.out.println("\nCharge Point Management");

        ChargePointManager chargePointManager =
                new ChargePointManager(stationManager);

        // O-1.3a: Add Charge Point
        System.out.println("Charge Point created: "
                + chargePointManager.createChargePoint(
                "CP-01", "Vienna Fast Charge"));

        System.out.println("Unknown Station accepted: "
                + chargePointManager.createChargePoint(
                "CP-02", "Unknown"));

        // O-1.3b: Assign Charging Mode
        System.out.println("Charging Mode assigned: "
                + chargePointManager.assignChargingMode(
                "CP-01", ChargingMode.AC));

        ChargePoint chargePoint =
                chargePointManager.viewChargePoint("CP-01");

        System.out.println("Charging Mode: "
                + chargePoint.getChargingMode());

        // O-1.3c: Initial Operating Status
        System.out.println("Operating Status: "
                + chargePoint.getOperatingStatus());

        // O-1.3e: Edit Charge Point
        System.out.println("Charge Point updated: "
                + chargePointManager.editChargePoint(
                "CP-01", "CP-01-Updated"));

        System.out.println("Updated Charge Point name: "
                + chargePointManager.viewChargePoint(
                "CP-01-Updated").getName());

        // O-1.3f: Delete Charge Point
        System.out.println("Charge Point deleted: "
                + chargePointManager.deleteChargePoint(
                "CP-01-Updated"));

        System.out.println("Repeated deletion successful: "
                + chargePointManager.deleteChargePoint(
                "CP-01-Updated"));

        // Equip the ten Stations with Charge Points
        int[][] chargePointConfiguration = {
                {2, 1},
                {1, 1},
                {2, 2},
                {3, 2},
                {1, 1},
                {2, 1},
                {2, 2},
                {3, 2},
                {1, 1},
                {2, 1}
        };

        int stationIndex = 0;

        for (Station station : stationManager.getStations()) {

            int[] configuration =
                    chargePointConfiguration[stationIndex++];

            for (ChargingMode mode : ChargingMode.values()) {

                int count = configuration[mode.ordinal()];

                for (int i = 1; i <= count; i++) {

                    String chargePointName = station.getName()
                            + "-" + mode.name() + "-" + i;

                    chargePointManager.createChargePoint(
                            chargePointName, station.getName());

                    chargePointManager.assignChargingMode(
                            chargePointName, mode);
                }
            }
        }

        // O-1.3d: View Charge Points of Station
        System.out.println("\nRegistered Charge Points: "
                + chargePointManager.getChargePoints().size());

        for (Station station : stationManager.getStations()) {

            System.out.println("\nStation: " + station.getName());

            System.out.println("Number of Charge Points: "
                    + chargePointManager.getChargePointsOfStation(
                    station.getName()).size());

            for (ChargePoint cp :
                    chargePointManager.getChargePointsOfStation(
                            station.getName())) {

                System.out.println(cp.getChargePointID()
                        + " | " + cp.getName()
                        + " | " + cp.getChargingMode()
                        + " | " + cp.getOperatingStatus());
            }
        }

        // Network Deletion Rules
        System.out.println("\nNetwork Deletion Rules");

        locationManager.createLocation(
                "Temporary Location", "Example Street 1");

        stationManager.createStation("Deletion Demo Station");

        stationManager.assignStationToLocation(
                "Deletion Demo Station", "Temporary Location");

        chargePointManager.createChargePoint(
                "Deletion Demo Charge Point", "Deletion Demo Station");

        chargePointManager.assignChargingMode(
                "Deletion Demo Charge Point", ChargingMode.AC);

        // O-1.1d: Prevent deletion of an occupied Location
        System.out.println("Deletion of Location with assigned Stations accepted: "
                + locationManager.deleteLocation("Temporary Location"));

        // O-1.2e: Prevent deletion of an occupied Station
        System.out.println("Deletion of Station with assigned Charge Points accepted: "
                + stationManager.deleteStation("Deletion Demo Station"));

        // Remove the temporary network in the correct order
        System.out.println("Charge Point deleted: "
                + chargePointManager.deleteChargePoint(
                "Deletion Demo Charge Point"));

        System.out.println("Station deleted: "
                + stationManager.deleteStation("Deletion Demo Station"));

        System.out.println("Location deleted: "
                + locationManager.deleteLocation("Temporary Location"));

        // Final Network Overview
        System.out.println("\nFinal Network Overview");

        System.out.println("Registered Locations: "
                + locationManager.getLocations().size());

        System.out.println("Registered Stations: "
                + stationManager.getStations().size());

        System.out.println("Registered Charge Points: "
                + chargePointManager.getChargePoints().size());
    }
}