package com.dev.parking.controller;

import com.dev.parking.entity.Ticket;
import com.dev.parking.entity.TicketStatus;
import com.dev.parking.entity.VehicleType;
import com.dev.parking.repository.TicketRepository;
import com.dev.parking.repository.TicketSpecifications;
import com.dev.parking.service.TicketService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketApiController {

    private final TicketRepository repo;
    private final TicketService service;

    public TicketApiController(TicketRepository repo, TicketService service) {
        this.repo = repo;
        this.service = service;
    }

    public record EntryRequest(@NotBlank @Size(max = 20) String plate, @NotNull VehicleType type) {}

    @PostMapping("/entry")
    public Ticket entry(@Valid @RequestBody EntryRequest request) {
        return service.manualEntry(request.plate(), request.type());
    }

    @GetMapping
    public List<Ticket> list(
            @RequestParam(required = false) TicketStatus status,
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) VehicleType vehicleType,
            @RequestParam(required = false) String plate
    ) {
        Sort s = parseSort(sort);

        Specification<Ticket> spec = Specification.where(TicketSpecifications.hasStatus(status))
                .and(TicketSpecifications.hasVehicleType(vehicleType))
                .and(TicketSpecifications.plateContains(plate));

        return repo.findAll(spec, s);
    }

    private Sort parseSort(String sort) {
        if (sort == null || sort.isBlank()) return Sort.unsorted();

        String[] parts = sort.split(",", -1);
        String field = parts[0].trim();
        if (parts.length > 2 || !List.of("id", "plate", "vehicleType", "status", "entryTime", "exitTime", "amount").contains(field)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid ticket sort");
        }
        Sort.Direction direction = parts.length == 1 ? Sort.Direction.ASC
                : Sort.Direction.fromOptionalString(parts[1].trim())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid sort direction"));
        return Sort.by(direction, field);
    }
}
