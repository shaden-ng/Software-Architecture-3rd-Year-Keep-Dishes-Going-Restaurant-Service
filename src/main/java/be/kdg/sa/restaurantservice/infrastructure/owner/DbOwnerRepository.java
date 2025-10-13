package be.kdg.sa.restaurantservice.infrastructure.owner;

import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import be.kdg.sa.restaurantservice.domain.owner.OwnerRepository;
import be.kdg.sa.restaurantservice.infrastructure.owner.jpa.JpaOwnerEntity;
import be.kdg.sa.restaurantservice.infrastructure.owner.jpa.JpaOwnerRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class DbOwnerRepository implements OwnerRepository {
    private final JpaOwnerRepository jpaOwnerRepository;

    public DbOwnerRepository(JpaOwnerRepository jpaOwnerRepository) {
        this.jpaOwnerRepository = jpaOwnerRepository;
    }

    @Override
    public void save(Owner owner) {
        JpaOwnerEntity entity = JpaOwnerEntity.fromDomain(owner);
        jpaOwnerRepository.save(entity);
    }

    @Override
    public Collection<Owner> getAllOwners() {
        return jpaOwnerRepository.findAll()
                .stream()
                .map(JpaOwnerEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Owner> getOwner(OwnerId id) {
        return jpaOwnerRepository.findById(id.id())
                .map(JpaOwnerEntity::toDomain);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaOwnerRepository.existsByEmailIgnoreCase(email);
    }
}
