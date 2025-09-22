package be.kdg.sa.restaurantservice.Repositories;


import be.kdg.sa.restaurantservice.domain.Owner;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnerRepository extends JpaRepository<Owner, Long> {}

