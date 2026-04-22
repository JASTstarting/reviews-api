package ru.javahomework.reviewsapi.service.impl;

import org.springframework.stereotype.Service;
import ru.javahomework.reviewsapi.model.Establishment;
import ru.javahomework.reviewsapi.model.EstablishmentRating;
import ru.javahomework.reviewsapi.model.Review;
import ru.javahomework.reviewsapi.repository.EstablishmentRepository;
import ru.javahomework.reviewsapi.service.EstablishmentService;

import java.util.List;
import java.util.Optional;

@Service
public class EstablishmentServiceImpl implements EstablishmentService {

    private final EstablishmentRepository repository;

    public EstablishmentServiceImpl(EstablishmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Establishment> getEstablishment(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Review> getReviews(Long establishmentId) {
        if (repository.findById(establishmentId).isEmpty()) {
            throw new RuntimeException("Заведение не найдено");
        }
        return repository.findReviewsByEstablishmentId(establishmentId);
    }

    @Override
    public Optional<EstablishmentRating> getRating(Long establishmentId) {
        return repository.findRatingByEstablishmentId(establishmentId)
                .or(() -> Optional.of(new EstablishmentRating(establishmentId, 0.0, 0)));
    }
}