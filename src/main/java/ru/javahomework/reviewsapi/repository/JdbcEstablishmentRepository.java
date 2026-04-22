package ru.javahomework.reviewsapi.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import ru.javahomework.reviewsapi.model.Establishment;
import ru.javahomework.reviewsapi.model.EstablishmentRating;
import ru.javahomework.reviewsapi.model.Review;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcEstablishmentRepository implements EstablishmentRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcEstablishmentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Establishment> establishmentMapper = (rs, rowNum) ->
            new Establishment(rs.getLong("id"), rs.getString("name"),
                    rs.getString("description"), rs.getString("address"));

    private final RowMapper<Review> reviewMapper = (rs, rowNum) ->
            new Review(rs.getLong("id"), rs.getLong("establishment_id"),
                    rs.getString("author_name"), rs.getInt("rating"),
                    rs.getString("comment"), rs.getTimestamp("created_at").toLocalDateTime());

    private final RowMapper<EstablishmentRating> ratingMapper = (rs, rowNum) ->
            new EstablishmentRating(rs.getLong("establishment_id"),
                    rs.getDouble("average_rating"), rs.getInt("review_count"));

    @Override
    public Optional<Establishment> findById(Long id) {
        String sql = "SELECT id, name, description, address FROM establishments WHERE id = ?";
        List<Establishment> list = jdbcTemplate.query(sql, establishmentMapper, id);
        return list.isEmpty() ? Optional.empty() : Optional.of(list.getFirst());
    }

    @Override
    public List<Review> findReviewsByEstablishmentId(Long establishmentId) {
        String sql = """
            SELECT id, establishment_id, author_name, rating, comment, created_at
            FROM reviews WHERE establishment_id = ? ORDER BY created_at DESC
            """;
        return jdbcTemplate.query(sql, reviewMapper, establishmentId);
    }

    @Override
    public Optional<EstablishmentRating> findRatingByEstablishmentId(Long establishmentId) {
        String sql = """
            SELECT establishment_id,
                   ROUND(AVG(rating), 2) as average_rating,
                   COUNT(*) as review_count
            FROM reviews WHERE establishment_id = ? GROUP BY establishment_id
            """;
        List<EstablishmentRating> list = jdbcTemplate.query(sql, ratingMapper, establishmentId);
        return list.isEmpty() ? Optional.empty() : Optional.of(list.getFirst());
    }
}