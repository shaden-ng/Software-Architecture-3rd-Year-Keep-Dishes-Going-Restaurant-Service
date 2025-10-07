package be.kdg.sa.restaurantservice.api.restaurant;

import be.kdg.sa.restaurantservice.api.DishDraftDto;
import be.kdg.sa.restaurantservice.api.DishDto;
import be.kdg.sa.restaurantservice.domain.dish.Dish;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public record RestaurantDto(
        String name,
        String street,
        String number,
        String postcode,
        String city,
        String country,
        String contactEmail,
        Map<String, String> openingHours,
        String logo,
        RestaurantType type,
        String priceCategory,
        List<DishDto> dishes,
        List<DishDraftDto> drafts
) {

    public static RestaurantDto fromDomain(final Restaurant restaurant) {
        return new RestaurantDto(
                restaurant.getName(),
                restaurant.getStreet(),
                restaurant.getNumber(),
                restaurant.getPostcode(),
                restaurant.getCity(),
                restaurant.getCountry(),
                restaurant.getContactEmail(),
                restaurant.getOpeningHours(),
                restaurant.getLogo(),
                restaurant.getType(),
                restaurant.getPriceCategory(),
                restaurant.getDishes().stream().map(DishDto::fromDomain).collect(Collectors.toList()),
                restaurant.getDrafts().stream().map(DishDraftDto::fromDomain).collect(Collectors.toList())
        );
    }
}
