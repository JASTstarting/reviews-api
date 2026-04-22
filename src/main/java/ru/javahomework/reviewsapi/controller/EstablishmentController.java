package ru.javahomework.reviewsapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.javahomework.reviewsapi.model.Establishment;
import ru.javahomework.reviewsapi.model.EstablishmentRating;
import ru.javahomework.reviewsapi.model.Review;
import ru.javahomework.reviewsapi.service.EstablishmentService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/establishments")
public class EstablishmentController {

    private final EstablishmentService service;

    public EstablishmentController(EstablishmentService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Establishment> getEstablishment(@PathVariable Long id) {
        return service.getEstablishment(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/reviews")
    public ResponseEntity<List<Review>> getReviews(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getReviews(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}/rating")
    public ResponseEntity<EstablishmentRating> getRating(@PathVariable Long id) {
        return service.getRating(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}