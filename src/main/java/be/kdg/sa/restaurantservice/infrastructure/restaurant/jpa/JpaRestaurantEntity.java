package be.kdg.sa.restaurantservice.infrastructure.restaurant.jpa;

import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;
import be.kdg.sa.restaurantservice.infrastructure.owner.jpa.JpaOwnerEntity;
import jakarta.persistence.*;
import lombok.Setter;

import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "restaurants")
public class JpaRestaurantEntity {

    @Id
    private UUID id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String street;
    @Column(nullable = false)
    private String number;
    @Column(nullable = false)
    private String postcode;
    @Column(nullable = false)
    private String city;
    @Column(nullable = false)
    private String country;
    @Column(nullable = false)
    private String contactEmail;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "restaurant_opening_hours",
            joinColumns = @JoinColumn(name = "restaurant_id")
    )
    @MapKeyColumn(name = "day")
    @Column(name = "hours")
    private Map<String, String> openingHours;

    private String logo;
    private boolean status;
    private boolean approved;

    @OneToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private JpaOwnerEntity owner;

    @Enumerated(value = EnumType.STRING)
    private RestaurantType type;

    protected JpaRestaurantEntity() {
    } // needed for JPA

    public JpaRestaurantEntity(UUID id/*, UUID ownerId*/, String name, String street, String number, String postcode, String city, String country, String contactEmail, Map<String, String> openingHours, String logo, boolean status, boolean approved, JpaOwnerEntity owner, RestaurantType type) {
        this.id = id;
//        this.ownerId = ownerId;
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
    }

    public static JpaRestaurantEntity fromDomain(Restaurant restaurant) {
        return new JpaRestaurantEntity(restaurant.getId().id(),/* restaurant.getOwner().getId().id(),*/ restaurant.getName(), restaurant.getStreet(), restaurant.getNumber(), restaurant.getPostcode(), restaurant.getCity(), restaurant.getCountry(), restaurant.getContactEmail(), restaurant.getOpeningHours(), restaurant.getLogo(), restaurant.isStatus(), restaurant.isApproved(), JpaOwnerEntity.fromDomain(restaurant.getOwner()), restaurant.getType());
    }

    public Restaurant toDomain() {
        return new Restaurant(new RestaurantId(id), /*new OwnerId(ownerId),*/ name, street, number, postcode, city, country, contactEmail, openingHours, logo, status, approved, owner.toDomain(), type);
    }
}
