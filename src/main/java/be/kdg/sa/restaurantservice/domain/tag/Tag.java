package be.kdg.sa.restaurantservice.domain.tag;


import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.Entity;

@Entity
@Getter
@AllArgsConstructor
public class Tag {
    @Id
    private TagId id;
    private String name;
}
