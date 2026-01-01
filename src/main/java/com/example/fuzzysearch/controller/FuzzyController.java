package com.example.fuzzysearch.controller;

import com.example.fuzzysearch.util.FuzzySearchUtil;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class FuzzyController {

    private final List<String> data = Arrays.asList(
            "Java Spring Boot",
            "Redis Cache Integration",
            "MongoDB Database",
            "REST API Development",
            "Microservices Architecture"
    );

    @GetMapping("/fuzzy")
    public List<String> fuzzySearch(
            @RequestParam String query,
            @RequestParam(defaultValue = "3") int threshold
    ) {

        return data.stream()
                .filter(d ->
                        FuzzySearchUtil.levenshtein(d, query) <= threshold
                )
                .collect(Collectors.toList());
    }
}
