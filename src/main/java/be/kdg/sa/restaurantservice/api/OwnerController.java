package be.kdg.sa.restaurantservice.api;

import be.kdg.sa.restaurantservice.application.OwnerService;
import be.kdg.sa.restaurantservice.domain.owner.Owner;
import be.kdg.sa.restaurantservice.domain.owner.OwnerId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/owners")
public class OwnerController {
    private final OwnerService ownerService;
    public OwnerController(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

@PostMapping
public ResponseEntity<OwnerDto> addOwner(@RequestBody AddOwnerDto dto) {
    Owner owner = ownerService.create(dto.name(), dto.email());
    return ResponseEntity.ok(OwnerDto.fromDomain(owner));
}
    public record AddOwnerDto(String name, String email) {}

    @GetMapping
    public ResponseEntity<Collection<OwnerDto>> getAllOwners() {
        var owners = ownerService.GetAllOwners()
                .stream()
                .map(OwnerDto::fromDomain)
                .toList();
        return ResponseEntity.ok(owners);
    }


    @GetMapping("/{id}")
    public Owner getOwner(@PathVariable UUID id) {
        Owner owner = ownerService.getOwner(new OwnerId(id));
        if (owner == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner not found with id: " + id);
        }
        return owner;
    }
}
