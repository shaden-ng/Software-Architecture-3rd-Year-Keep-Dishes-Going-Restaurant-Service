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

   @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "restaurant_id")
    private List<Dish> dishes = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "restaurant_id")
    private List<DishDraft> drafts = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private RestaurantType type;
    @Setter
    private String priceCategory;

    public void calculatePriceCategory(PriceCriteriaContext priceCriteriaContext, double averagePrice) {
        this.priceCategory = priceCriteriaContext.calculatePriceCategory(averagePrice);
    }


//    public void addOwner(Owner owner) {
//        this.owner = owner;
//        if (owner.getRestaurant() != this) {
//            owner.setRestaurant(this);
//        }
//    }

}
