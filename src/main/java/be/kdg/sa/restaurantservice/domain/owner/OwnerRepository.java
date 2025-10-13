package be.kdg.sa.restaurantservice.domain.owner;

import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;

@Repository
public interface OwnerRepository {
    void save(Owner owner);

    Collection<Owner> getAllOwners();

    Optional<Owner> getOwner(OwnerId id);

    boolean existsByEmail(String email);
}
