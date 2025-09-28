package be.kdg.sa.restaurantservice.domain.owner;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

public class Owner {
    @Id
    @Setter
    @Getter
    private OwnerId id;
    @Getter
    @Setter
    private String name;
    @Getter
    private String email;

    //    @Getter
//    @OneToOne(mappedBy = "owner", cascade = CascadeType.ALL, optional = false)
//    private Restaurant restaurant;

//    public void assignRestaurant(Restaurant restaurant) {
//        if (this.restaurant != null) {
//            throw new IllegalStateException("Owner already has a restaurant assigned");
//        }
//        this.restaurant = restaurant;
//    }

    public Owner() {}

    public Owner(OwnerId id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
    public Owner(String name) {
        this.name = name;
    }

//    public void setRestaurant(Restaurant restaurant) {
//        this.restaurant = restaurant;
//        if (restaurant.getOwner() != this) {
//            restaurant.setOwner(this);
//        }
//    }
}

