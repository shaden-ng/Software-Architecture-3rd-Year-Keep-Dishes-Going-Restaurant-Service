package be.kdg.sa.restaurantservice.domain;
import jakarta.persistence.*;

public class Owner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private OwnerId id;

    private String name;
    private String email;

    public OwnerId getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public void setId(OwnerId id) {
        this.id = id;
    }

    @OneToOne(mappedBy = "owner", cascade = CascadeType.ALL, optional = false)
    private Restaurant restaurant;


    public void assignRestaurant(Restaurant restaurant) {
        if (this.restaurant != null) {
            throw new IllegalStateException("Owner already has a restaurant assigned");
        }
        this.restaurant = restaurant;
    }

    public Owner() {}
    public Owner(OwnerId id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
    public Owner(String name) {
        this.name = name;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
        if (restaurant.getOwner() != this) {
            restaurant.setOwner(this);
        }
    }
}

