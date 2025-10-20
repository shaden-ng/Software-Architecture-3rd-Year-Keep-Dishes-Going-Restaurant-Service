package be.kdg.sa.restaurantservice.api.restaurant;

import be.kdg.sa.restaurantservice.api.dish.DishDraftDto;
import be.kdg.sa.restaurantservice.api.dish.DishDto;
import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import be.kdg.sa.restaurantservice.domain.restaurant.RestaurantType;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public record RestaurantDto(
        UUID id,
        String name,
        String street,
        String number,
        String postcode,
        String city,
        String country,
        String contactEmail,
        List<OpeningHourDto> openingHours, // updated type
        String logo,
        RestaurantType type,
        String priceCategory,
        List<DishDto> dishes,
        List<DishDraftDto> drafts
) {

    public static RestaurantDto fromDomain(final Restaurant restaurant) {
        List<OpeningHourDto> openingHourDtos = restaurant.getOpeningHours()
                .stream()
                .map(oh -> new OpeningHourDto(
                        oh.getDay().name(),
                        oh.getOpen().toString(),
                        oh.getClose().toString()
                ))
                .collect(Collectors.toList());

        return new RestaurantDto(
                restaurant.getId().id(),
                restaurant.getName(),
                restaurant.getStreet(),
                restaurant.getNumber(),
                restaurant.getPostcode(),
                restaurant.getCity(),
                restaurant.getCountry(),
                restaurant.getContactEmail(),
                openingHourDtos,
                restaurant.getLogo(),
                restaurant.getType(),
                restaurant.getPriceCategory(),
                restaurant.getDishes().stream().map(DishDto::fromDomain).collect(Collectors.toList()),
                restaurant.getDrafts().stream().map(DishDraftDto::fromDomain).collect(Collectors.toList())
        );
    }

    public record OpeningHourDto(
            String day,
            String open,
            String close
    ) {}
}
