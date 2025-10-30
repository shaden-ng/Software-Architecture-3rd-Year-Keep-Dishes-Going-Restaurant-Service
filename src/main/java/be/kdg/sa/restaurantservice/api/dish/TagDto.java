package be.kdg.sa.restaurantservice.api.dish;

import be.kdg.sa.restaurantservice.domain.tag.Tag;
import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
public record TagDto(String name) {
    public static TagDto fromDomain(Tag tag) {
        return new TagDto(tag.getName());
    }
}
