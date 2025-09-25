package be.kdg.sa.restaurantservice.api;

import be.kdg.sa.restaurantservice.domain.Owner;
import be.kdg.sa.restaurantservice.domain.OwnerId;
import be.kdg.sa.restaurantservice.domain.OwnerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("/owners")
public class OwnerController {

    private final OwnerRepository ownerRepository;

    public OwnerController(OwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }


    @PostMapping
    public Owner createOwner(@RequestBody Owner owner) {
        if (owner.getId() == null) {
            owner.setId(new OwnerId(UUID.randomUUID()));
        }
        return ownerRepository.AddOwner(owner);
    }

    @GetMapping
    public Collection<Owner> getAllOwners() {
        return ownerRepository.GetAllOwners();
    }

    @GetMapping("/{id}")
    public Owner getOwner(@PathVariable UUID id) {
        Owner owner = ownerRepository.GetOwner(new OwnerId(id));
        if (owner == null) {
            throw new RuntimeException("Owner not found with id: " + id);
        }
        return owner;
    }
}
