package be.kdg.sa.restaurantservice.infrastructure.tag.jpa;

import be.kdg.sa.restaurantservice.domain.dish.Tag;
import jakarta.persistence.*;

@Entity
@Table(name = "tags")
public class JpaTagEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    protected JpaTagEntity() {}

    public JpaTagEntity(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public static JpaTagEntity fromDomain(Tag tag) {
        return new JpaTagEntity(tag.getId(), tag.getName());
    }

    public Tag toDomain() {
        return new Tag(id, name);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
