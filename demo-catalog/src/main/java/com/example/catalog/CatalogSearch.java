package com.example.catalog;

import java.util.List;
import java.util.Locale;
import java.util.Objects;

public final class CatalogSearch {
    public List<String> search(List<String> names, String query) {
        Objects.requireNonNull(names, "names");
        String term = Objects.requireNonNull(query, "query").strip().toLowerCase(Locale.ROOT);
        return names.stream().filter(name -> name.toLowerCase(Locale.ROOT).contains(term)).toList();
    }
}
