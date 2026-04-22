package ru.javahomework.reviewsapi.repository;

import ru.javahomework.reviewsapi.model.Establishment;
import ru.javahomework.reviewsapi.model.EstablishmentRating;
import ru.javahomework.reviewsapi.model.Review;

import java.util.List;
import java.util.Optional;

public interface EstablishmentRepository {
    Optional<Establishment> findById(Long id);
    List<Review> findReviewsByEstablishmentId(Long establishmentId);
    Optional<EstablishmentRating> findRatingByEstablishmentId(Long establishmentId);
}