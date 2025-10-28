package be.kdg.sa.restaurantservice.domain.dish;

import java.util.Optional;

public interface TagRepository {
    Optional<Tag> findById(Long id);
    Tag save(Tag tag);
}

