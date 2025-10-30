package be.kdg.sa.restaurantservice.infrastructure.tag;

import be.kdg.sa.restaurantservice.domain.tag.Tag;
import be.kdg.sa.restaurantservice.domain.tag.TagId;
import be.kdg.sa.restaurantservice.domain.tag.TagRepository;
import be.kdg.sa.restaurantservice.infrastructure.tag.jpa.JpaTagEntity;
import be.kdg.sa.restaurantservice.infrastructure.tag.jpa.JpaTagRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class DbTagRepository implements TagRepository {
    private final JpaTagRepository jpaTagRepository;

    public DbTagRepository(JpaTagRepository jpaTagRepository) {
        this.jpaTagRepository = jpaTagRepository;
    }

    @Override
    public Optional<Tag> findById(TagId id) {
        return jpaTagRepository.findById(id.id()).map(JpaTagEntity::toDomain);
    }

    @Override
    public Optional<Tag> findByName(String name) {
        return jpaTagRepository.findByName(name).map(JpaTagEntity::toDomain);
    }

    @Override
    public Tag save(Tag tag) {
        JpaTagEntity entity = new JpaTagEntity(null, tag.getName());
        return jpaTagRepository.save(entity).toDomain();
    }

//    public JpaTagEntity resolveTag(Tag tag) {
//        if (tag.getId() != null) {
//            return jpaTagRepository.findById(tag.getId())
//                    .orElseThrow(() -> new IllegalStateException("Tag not found: " + tag.getId()));
//        } else {
//            return jpaTagRepository.findAll().stream()
//                    .filter(t -> t.getName().equalsIgnoreCase(tag.getName()))
//                    .findFirst()
//                    .orElseGet(() -> jpaTagRepository.save(new JpaTagEntity(null, tag.getName())));
//        }
//    }
}
