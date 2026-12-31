package com.example.biblio.projections;

public record SearchResult(
        String paper_id,
        String title,
        String snippet,
        double rank
) {
}
