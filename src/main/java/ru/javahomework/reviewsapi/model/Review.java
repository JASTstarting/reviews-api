package ru.javahomework.reviewsapi.model;

import java.time.LocalDateTime;

public record Review(Long id, Long establishmentId, String authorName,
                     Integer rating, String comment, LocalDateTime createdAt) {}