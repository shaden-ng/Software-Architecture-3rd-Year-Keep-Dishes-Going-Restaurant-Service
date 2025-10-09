package be.kdg.sa.restaurantservice.api.dish;

import be.kdg.sa.restaurantservice.domain.dish.DishAvailability;
import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
public record UpdateAvailabilityDto(DishAvailability availability) {
}
