package be.kdg.sa.restaurantservice.api;

import be.kdg.sa.restaurantservice.application.OwnerService;
import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import be.kdg.sa.restaurantservice.domain.owner.OwnerRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("/api/owners")
public class OwnerController {

    private final OwnerRepository ownerRepository;
    private final OwnerRepository dbOwners;
    private final OwnerService ownerService;
    public OwnerController(@Qualifier("inMemoryOwnerRepository") OwnerRepository ownerRepository, @Qualifier("dbOwnerRepository") OwnerRepository dbOwners, OwnerService ownerService) {
        this.ownerRepository = ownerRepository;
        this.dbOwners = dbOwners;
        this.ownerService = ownerService;
    }


    @PostMapping
    public Owner createOwner(@RequestBody Owner owner) {
        return ownerService.create(owner.getName(), owner.getEmail());
    }

    @GetMapping
    public Collection<Owner> getAllOwners() {
        return ownerRepository.getAllOwners();
    }

    @GetMapping("/{id}")
    public Owner getOwner(@PathVariable UUID id) {
        Owner owner = ownerRepository.getOwner(new OwnerId(id));
        if (owner == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner not found with id: " + id);
        }
        return owner;
    }
}
