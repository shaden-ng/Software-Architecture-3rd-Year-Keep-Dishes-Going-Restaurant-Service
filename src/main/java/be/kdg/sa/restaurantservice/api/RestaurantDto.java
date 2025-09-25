package be.kdg.sa.restaurantservice.api;

import be.kdg.sa.restaurantservice.domain.Restaurant;
import be.kdg.sa.restaurantservice.domain.RestaurantId;
import be.kdg.sa.restaurantservice.domain.RestaurantType;

import java.util.Map;

public record RestaurantDto(RestaurantId id, String name, String street, String number, String postcode, String city,
                            String country, String contactEmail, Map<String, String> openingHours, String logo,
                            RestaurantType type) {
    public static RestaurantDto from(final Restaurant restaurant) {
        return new RestaurantDto(restaurant.getId(), restaurant.getName(), restaurant.getStreet(), restaurant.getNumber(), restaurant.getPostcode(), restaurant.getCity(), restaurant.getCountry(), restaurant.getContactEmail(), restaurant.getOpeningHours(), restaurant.getLogo(), restaurant.getType());
    }
}
