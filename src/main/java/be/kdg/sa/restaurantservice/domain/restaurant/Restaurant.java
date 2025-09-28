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
    @Id
    private RestaurantId id;
    private String name;
    private String street;
    private String number;
    private String postcode;
    private String city;
    private String country;
    private String contactEmail;

    @ElementCollection
    private Map<String, String> openingHours;

    private String logo;
    private boolean status;
    private boolean approved;

    @OneToOne
    @Setter
    @JoinColumn(name = "owner_id")
    private Owner owner;

    @Enumerated(EnumType.STRING)
    private RestaurantType type;


    public void addOwner(Owner owner) {
        this.owner = owner;
        if (owner.getRestaurant() != this) {
            owner.setRestaurant(this);
        }
    }

}
