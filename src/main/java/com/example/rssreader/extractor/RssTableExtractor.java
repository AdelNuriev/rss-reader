package com.example.rssreader.extractor;

import com.example.rssreader.model.RssTable;
import org.springframework.jdbc.core.ResultSetExtractor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class RssTableExtractor implements ResultSetExtractor<List<RssTable>> {
    @Override
    public List<RssTable> extractData(ResultSet rs) throws SQLException {
        Map<Long, RssTable> map = new LinkedHashMap<>();

        while (rs.next()) {
            Long id = rs.getLong("id");
            RssTable rss = map.get(id);

            if (rss == null) {
                rss = RssTable.builder()
                        .id(rs.getInt("id"))
                        .title(rs.getString("title"))
                        .quid(rs.getString("quid"))
                        .link(rs.getString("link"))
                        .description(rs.getString("description"))
                        .publishedDate(rs.getTimestamp("publishedDate").toLocalDateTime())
                        .author(rs.getString("author"))
                        .categories(new ArrayList<>())
                        .build();
                map.put(id, rss);
            }

            String categoryName = rs.getString("category_name");
            if (categoryName != null) {
                rss.getCategories().add(categoryName);
            }
        }
        return new ArrayList<>(map.values());
    }
}

