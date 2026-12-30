package com.example.biblio.projections;

public record SearchResult(
        String id,
        String title,
        String authors,
        String categories,
        String snippet,
        double rank
) {
}
