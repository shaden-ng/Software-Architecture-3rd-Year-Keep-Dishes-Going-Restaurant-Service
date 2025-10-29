package be.kdg.sa.restaurantservice.infrastructure.restaurant.jpa;

import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantId;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;
import be.kdg.sa.restaurantservice.infrastructure.dish.jpa.JpaDishEntity;
import be.kdg.sa.restaurantservice.infrastructure.dishDraft.jpa.JpaDishDraftEntity;
import be.kdg.sa.restaurantservice.infrastructure.owner.jpa.JpaOwnerEntity;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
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
    private List<JpaOpeningHour> openingHours;

    @Column(nullable = false)
    private String logo;
    private boolean status;
    private boolean approved;

    @OneToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private JpaOwnerEntity owner;

    @Enumerated(value = EnumType.STRING)
    private RestaurantType type;
    private String priceCategory;
    protected JpaRestaurantEntity() {
    }

    public JpaRestaurantEntity(
            UUID id,
            String name,
            String street,
            String number,
            String postcode,
            String city,
            String country,
            String contactEmail,
            List<JpaOpeningHour> openingHours,
            String logo,
            boolean status,
            boolean approved,
            JpaOwnerEntity owner,
            RestaurantType type,
            String priceCategory
    ) {
        this.id = id;
        this.name = name;
        this.street = street;
        this.number = number;
        this.postcode = postcode;
        this.city = city;
        this.country = country;
        this.contactEmail = contactEmail;
        this.openingHours = openingHours != null ? openingHours : new ArrayList<>(); // ensure not null
        this.logo = logo;
        this.status = status;
        this.approved = approved;
        this.owner = owner;
        this.type = type;
        this.priceCategory = priceCategory;
    }


    public static JpaRestaurantEntity fromDomain(Restaurant restaurant) {

        List<JpaOpeningHour> jpaOpeningHours = restaurant.getOpeningHours() != null
                ? restaurant.getOpeningHours().stream()
                .map(JpaOpeningHour::fromDomain)
                .toList()
                : new ArrayList<>();

        return new JpaRestaurantEntity(
                restaurant.getId().id(),
                restaurant.getName(),
                restaurant.getStreet(),
                restaurant.getNumber(),
                restaurant.getPostcode(),
                restaurant.getCity(),
                restaurant.getCountry(),
                restaurant.getContactEmail(),
                jpaOpeningHours,
                restaurant.getLogo(),
                restaurant.isStatus(),
                restaurant.isApproved(),
                JpaOwnerEntity.fromDomain(restaurant.getOwner()),
                restaurant.getType(),
                restaurant.getPriceCategory()
        );
    }

    public Restaurant toDomain() {

        List<be.kdg.sa.restaurantservice.domain.restaurant.OpeningHour> domainOpeningHours = openingHours != null
                ? openingHours.stream().map(JpaOpeningHour::toDomain).toList()
                : new ArrayList<>();

        return new Restaurant(
                new RestaurantId(id),
                name,
                street,
                number,
                postcode,
                city,
                country,
                contactEmail,
                domainOpeningHours,
                logo,
                status,
                approved,
                owner.toDomain(),
                type,
                priceCategory
        );
    }
}
