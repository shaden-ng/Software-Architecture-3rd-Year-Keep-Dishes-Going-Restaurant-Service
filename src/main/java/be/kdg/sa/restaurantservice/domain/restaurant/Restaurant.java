package be.kdg.sa.restaurantservice.domain.restaurant;

import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.owner.Owner;
import jakarta.persistence.*;
import lombok.*;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.util.ArrayList;
import java.util.List;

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
    private List<OpeningHour> openingHours;
    private String logo;
    private boolean status;
    private boolean approved;
    private Owner owner;
    private RestaurantType type;
    private String priceCategory;
    private List<Dish> dishes;
    private List<DishDraft> drafts;

    // Only for adding a restaurant!
    public Restaurant(RestaurantId id, String name, String street, String number, String postcode, String city, String country, String contactEmail, List<OpeningHour> openingHours, String logo, boolean status, boolean approved, Owner owner, RestaurantType type) {
        this.id = id;
        this.name = name;
        this.street = street;
        this.number = number;
        this.postcode = postcode;
        this.city = city;
        this.country = country;
        this.contactEmail = contactEmail;
        this.openingHours = openingHours != null ? openingHours : new ArrayList<>();
        this.logo = logo;
        this.status = status;
        this.approved = approved;
        this.owner = owner;
        this.type = type;
        this.drafts = new ArrayList<>();
        this.dishes = new ArrayList<>();
        this.priceCategory = "Unknown";
    }

    public void openRestaurant(){
        this.status = !status;
    }

    public void updatePriceCategory(String priceCategory){
        this.priceCategory = priceCategory;
    }
}
