package be.kdg.sa.restaurantservice.domain.restaurant;

import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.PriceCriteriaContext;
import be.kdg.sa.restaurantservice.domain.owner.Owner;
import jakarta.persistence.*;
import lombok.*;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.util.ArrayList;
import java.util.List;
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
    @Setter
    private boolean status;
    private boolean approved;

    @OneToOne
    @Setter
    @JoinColumn(name = "owner_id")
    private Owner owner;

    @Enumerated(EnumType.STRING)
    private RestaurantType type;

    @Setter
    private String priceCategory;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "restaurant_id")
    private List<Dish> dishes;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "restaurant_id")
    private List<DishDraft> drafts;

    // Only for adding a restaurant!
    public Restaurant(RestaurantId id, String name, String street, String number, String postcode, String city, String country, String contactEmail, Map<String, String> openingHours, String logo, boolean status, boolean approved, Owner owner, RestaurantType type) {
        this.id = id;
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
        this.approved = approved;
        this.owner = owner;
        this.type = type;
        this.drafts = new ArrayList<>();
        this.dishes = new ArrayList<>();
        this.priceCategory = "Unknown";
    }

    public String calculatePriceCategory(PriceCriteriaContext priceCriteriaContext) {
        double averagePrice = dishes.stream()
                .mapToDouble(Dish::getPrice)
                .average()
                .orElse(0.0);

        return priceCriteriaContext.calculatePriceCategory(averagePrice);
    }

}
