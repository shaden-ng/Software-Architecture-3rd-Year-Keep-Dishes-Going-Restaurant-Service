package be.kdg.sa.restaurantservice.api.restaurant;

import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
public record OpeningHourDto(String day, String open, String close) {
}
