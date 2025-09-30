package be.kdg.sa.restaurantservice.api.restaurant;

import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;

import java.util.Map;

public record RestaurantDto(String name, String street, String number, String postcode, String city,
                            String country, String contactEmail, Map<String, String> openingHours, String logo,
                            RestaurantType type) {

    public static RestaurantDto fromDomain(final Restaurant restaurant) {
        return new RestaurantDto(restaurant.getName(), restaurant.getStreet(), restaurant.getNumber(), restaurant.getPostcode(), restaurant.getCity(), restaurant.getCountry(), restaurant.getContactEmail(), restaurant.getOpeningHours(), restaurant.getLogo(), restaurant.getType());
    }
}
