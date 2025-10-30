package be.kdg.sa.restaurantservice.infrastructure.tag.jpa;

import be.kdg.sa.restaurantservice.domain.tag.Tag;
import be.kdg.sa.restaurantservice.domain.tag.TagId;
import jakarta.persistence.*;
import lombok.Getter;

import java.util.UUID;

@Getter
@Entity
@Table(name = "tags")
public class JpaTagEntity {
    @Id
    private UUID id;
    private String name;

    protected JpaTagEntity() {}

    public JpaTagEntity(UUID id, String name) {
        this.id = id;
        this.name = name;
    }

    public static JpaTagEntity fromDomain(Tag tag) {
        return new JpaTagEntity(tag.getId().id(), tag.getName());
    }

    public Tag toDomain() {
        return new Tag(
                new TagId(id),
                name);
    }

}
