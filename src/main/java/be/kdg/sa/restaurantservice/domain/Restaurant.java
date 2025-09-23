package be.kdg.sa.restaurantservice.domain;

import lombok.*;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.util.Map;

@AllArgsConstructor
@AggregateRoot
@Getter
public class Restaurant {
    private RestaurantId id; // keycloak Id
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

    private RestaurantType type;
    private Owner owner;

    public void AddOwner(final OwnerId ownerid, String name, String email){
        owner = new Owner(ownerid, name, email);
    }
}
