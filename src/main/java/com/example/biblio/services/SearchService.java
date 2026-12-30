package com.example.biblio.services;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import com.example.biblio.projections.SearchResult;

import java.util.List;


@Service
public class SearchService {
    private final JdbcClient jdbcClient;

    public SearchService(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public List<SearchResult> search(String rawQuery, int limit) {
        if (rawQuery == null || rawQuery.isBlank()) {
            return List.of();
        }

        String sql = """
            SELECT
                id,
                title,
                authors,
                categories,
                ts_headline(
                    'english',
                    abstract,
                    websearch_to_tsquery('english', :query),
                    'StartSel=<mark>, StopSel=</mark>, MaxWords=35, MinWords=15'
                ) AS snippet,
                ts_rank_cd(search_vector, websearch_to_tsquery('english', :query)) AS rank
            FROM papers
            WHERE search_vector @@ websearch_to_tsquery('english', :query)
            ORDER BY rank DESC
            LIMIT :limit
            """;

        return jdbcClient.sql(sql)
                .param("query", rawQuery)
                .param("limit", limit)
                .query(SearchResult.class)
                .list();
    }

}

