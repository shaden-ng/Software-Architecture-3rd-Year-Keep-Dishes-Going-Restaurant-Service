package be.kdg.sa.restaurantservice.api;

import be.kdg.sa.restaurantservice.application.OwnerService;
import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("/api/owners")
public class OwnerController {
//    private final OwnerRepository ownerRepository;
    private final OwnerService ownerService;
    public OwnerController(/*@Qualifier("dbOwnerRepository") OwnerRepository ownerRepository, */OwnerService ownerService) {
//        this.ownerRepository = ownerRepository;
        this.ownerService = ownerService;
    }


    @PostMapping
    public Owner createOwner(@RequestBody Owner owner) {
        return ownerService.create(owner.getName(), owner.getEmail());
    }

    @GetMapping
    public Collection<Owner> getAllOwners() {
//        return ownerRepository.getAllOwners();
        return ownerService.GetAllOwners();
    }

    @GetMapping("/{id}")
    public Owner getOwner(@PathVariable UUID id) {
//        Owner owner = ownerRepository.getOwner(new OwnerId(id));
        Owner owner = ownerService.getOwner(new OwnerId(id));
        if (owner == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner not found with id: " + id);
        }
        return owner;
    }
}
