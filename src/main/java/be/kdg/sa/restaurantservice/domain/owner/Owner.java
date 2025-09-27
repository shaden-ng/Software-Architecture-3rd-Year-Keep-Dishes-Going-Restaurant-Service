package be.kdg.sa.restaurantservice.domain.owner;


import org.jmolecules.ddd.annotation.Entity;

@Entity
public class Owner {
    private OwnerId id; // keycloak Id
    private String name;
    private String email;


    public Owner(OwnerId id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
}
