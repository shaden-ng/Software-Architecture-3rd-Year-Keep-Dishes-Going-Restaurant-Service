package be.kdg.sa.restaurantservice.domain.owner;

import be.kdg.sa.restaurantservice.domain.restaurant.Restaurant;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToOne;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.jmolecules.ddd.annotation.Entity;


@Entity
@AllArgsConstructor
@Getter
public class Owner {
    @Id
    private OwnerId id;
    private String name;
    private String email;

//    public Owner(OwnerId id, String name, String email) {
//        this.id = id;
//        this.name = name;
//        this.email = email;
//    }
}

