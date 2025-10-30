package be.kdg.sa.restaurantservice.domain.tag;

import java.util.Optional;
import java.util.UUID;

public interface TagRepository {
    Optional<Tag> findById(TagId id);
    Optional<Tag> findByName(String name);
    Tag save(Tag tag);
}

