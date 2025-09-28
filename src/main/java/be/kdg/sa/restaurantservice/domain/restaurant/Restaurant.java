package be.kdg.sa.restaurantservice.domain.restaurant;

import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import jakarta.persistence.*;
import lombok.*;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.util.Map;

@AllArgsConstructor
@AggregateRoot
@Getter
public class Restaurant {
    private RestaurantId id;
    private OwnerId ownerId;
    @Setter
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
//    @Enumerated(EnumType.STRING)
    private RestaurantType type;

//    @Setter
//    @OneToOne(mappedBy = "restaurant", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private Owner owner;

//    public void addOwner(Owner owner) {
//        this.owner = owner;
//        if (owner.getRestaurant() != this) {
//            owner.setRestaurant(this);
//        }
//    }

}
