package be.kdg.sa.restaurantservice.infrastructure.tag.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaTagRepository extends JpaRepository<JpaTagEntity, Long> {}

