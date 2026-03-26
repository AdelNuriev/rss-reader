package com.example.rssreader.repository;

import com.example.rssreader.extractor.RssTableExtractor;
import com.example.rssreader.model.RssTable;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class RssRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RssTableExtractor rssTableExtractor;

    public RssRepository(JdbcTemplate jdbcTemplate, RssTableExtractor rssTableExtractor) {
        this.jdbcTemplate = jdbcTemplate;
        this.rssTableExtractor = rssTableExtractor;
    }

    public List<RssTable> findAll() {
        String sql = "SELECT r.id, r.title, r.quid, r.link, r.description, r.published_date, r.author, " +
                "c.name as category_name " +
                "FROM rss_table r " +
                "LEFT JOIN categories c ON r.id = c.rss_table_id " +
                "ORDER BY r.published_date desc";
        return jdbcTemplate.query(sql, rssTableExtractor);
    }

    public Optional<RssTable> findByTitle(String title) {
        String sql = "SELECT r.id, r.title, r.quid, r.link, r.description, r.published_date, r.author, " +
                "c.name as category_name " +
                "FROM rss_table r " +
                "LEFT JOIN categories c on r.id = c.rss_table_id " +
                "WHERE r.title = ?";

        List<RssTable> results = jdbcTemplate.query(sql, rssTableExtractor, title);
        return !results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    public void save(RssTable rssTable) {
        String sqlForRssTable = "INSERT INTO rss_table (title, quid, link, description, author) VALUES (?, ?, ?, ?, ?) RETURNING id";
        String sqlForCategoriesTable = "INSERT INTO categories (name, rss_table_id) VALUES (?, ?)";

        Integer rssTableId = jdbcTemplate.queryForObject(sqlForRssTable, Integer.class,
                rssTable.getTitle(),
                rssTable.getQuid(),
                rssTable.getLink(),
                rssTable.getDescription(),
                rssTable.getAuthor());

        if (rssTable.getCategories() != null && !rssTable.getCategories().isEmpty()) {
            jdbcTemplate.batchUpdate(sqlForCategoriesTable, new BatchPreparedStatementSetter() {
                @Override
                public void setValues(PreparedStatement ps, int i) throws SQLException {
                    ps.setString(1, rssTable.getCategories().get(i));
                    ps.setInt(2, rssTableId);
                }

                @Override
                public int getBatchSize() {
                    return rssTable.getCategories().size();
                }
            });
        }
    }

    public void deleteById(Integer id) {
        String sqlForRssTable = "DELETE FROM rss_table WHERE id = ?";
        String sqlForCategoriesTable = "DELETE FROM categories WHERE rss_table_id = ?";

        jdbcTemplate.update(sqlForRssTable, id);
        jdbcTemplate.update(sqlForCategoriesTable, id);
    }
}
