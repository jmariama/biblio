package com.example.biblio.controller;

import com.example.biblio.projections.SearchResult;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.biblio.services.SearchService;

import java.util.List;

@Controller
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping("/")
    public String searchPage(@RequestParam(name = "q", required = false) String query, Model model) {
        model.addAttribute("query", query);
        if (query != null && !query.isBlank()) {
            model.addAttribute("results", searchService.search(query, 25));
        }
        return "index";
    }

    @GetMapping("/search")
    public String search(@RequestParam(name = "q", required = false, defaultValue = "") String query, Model model) {
        List<SearchResult> results = query.isBlank() ? List.of() : searchService.search(query, 25);

        model.addAttribute("query", query);
        model.addAttribute("results", results);
        model.addAttribute("count", results.size());
        return "results"; // Maps to src/main/resources/templates/results.html
    }
}

