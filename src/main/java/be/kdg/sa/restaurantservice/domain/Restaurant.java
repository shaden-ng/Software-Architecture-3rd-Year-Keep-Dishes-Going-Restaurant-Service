package be.kdg.sa.restaurantservice.domain;

import java.util.Date;
import java.util.Map;

public class Restaurant {
    private String restaurantId; // keycloak Id
    private String name;
    private String street;
    private String number;
    private String postcode;
    private String city;
    private String country;
    private String contactEmail;
    private Map<String, String> openingHours;
    private String logo;
    private boolean status;

    private RestaurantType restaurantType;

    public Restaurant(String restaurantId, String name, String street, String number, String postcode, String city, String country, String contactEmail, Map<String, String> openingHours, String logo, boolean status, RestaurantType restaurantType) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.street = street;
        this.number = number;
        this.postcode = postcode;
        this.city = city;
        this.country = country;
        this.contactEmail = contactEmail;
        this.openingHours = openingHours;
        this.logo = logo;
        this.status = status;
        this.restaurantType = restaurantType;
    }
}

