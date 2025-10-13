package be.kdg.sa.restaurantservice.domain.owner;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.Entity;


@Entity
@AllArgsConstructor
@Getter
public class Owner {
    @Id
    private OwnerId id;
    private String name;
    private String email;
}

