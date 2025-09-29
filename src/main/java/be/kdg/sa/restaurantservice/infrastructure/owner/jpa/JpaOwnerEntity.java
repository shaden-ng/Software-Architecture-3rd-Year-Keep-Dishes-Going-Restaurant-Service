package be.kdg.sa.restaurantservice.infrastructure.owner.jpa;


import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "owners")
public class JpaOwnerEntity {
    @Id
    private UUID id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String email;

    protected JpaOwnerEntity() {}

    private JpaOwnerEntity(UUID id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public static JpaOwnerEntity fromDomain(Owner owner) {
        return new JpaOwnerEntity(owner.getId().id(), owner.getName(), owner.getEmail());
    }

    public Owner toDomain() {
        return new Owner(new OwnerId(id), name, email);
    }
}
