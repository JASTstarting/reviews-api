package ru.javahomework.reviewsapi.service;

import ru.javahomework.reviewsapi.model.Establishment;
import ru.javahomework.reviewsapi.model.EstablishmentRating;
import ru.javahomework.reviewsapi.model.Review;

import java.util.List;
import java.util.Optional;

public interface EstablishmentService {
    Optional<Establishment> getEstablishment(Long id);
    List<Review> getReviews(Long establishmentId);
    Optional<EstablishmentRating> getRating(Long establishmentId);
}