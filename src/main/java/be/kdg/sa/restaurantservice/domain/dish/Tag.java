package be.kdg.sa.restaurantservice.domain.dish;


import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.Entity;

@Entity
@Getter
public class Tag {
    @Id
    private Long id;

    private String name;

    public Tag(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
