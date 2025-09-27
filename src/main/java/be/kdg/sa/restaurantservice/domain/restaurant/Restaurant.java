package be.kdg.sa.restaurantservice.domain.restaurant;

import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import lombok.*;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.util.Map;

@AllArgsConstructor
@AggregateRoot
@Getter
public class Restaurant {
    private RestaurantId id; // keycloak Id
    private OwnerId ownerId;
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

}
