package be.kdg.sa.restaurantservice.domain.restaurant;

import be.kdg.sa.restaurantservice.domain.owner.Owner;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.jmolecules.ddd.annotation.AggregateRoot;
import org.jmolecules.ddd.annotation.Identity;

import java.util.Map;

@AllArgsConstructor
@NoArgsConstructor
@AggregateRoot
@Getter
public class Restaurant {
    @Identity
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
    private boolean approved;

    @OneToOne
    @JoinColumn(name = "owner_id")
    private Owner owner;

    @Enumerated(EnumType.STRING)
    private RestaurantType type;

    public RestaurantId getId() {
        return id;
    }

    public void addOwner(Owner owner) {
        this.owner = owner;
        if (owner.getRestaurant() != this) {
            owner.setRestaurant(this);
        }
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public void setName(String name) {
        this.name = name;
    }
}
