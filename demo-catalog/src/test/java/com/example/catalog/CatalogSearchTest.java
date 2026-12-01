package com.example.catalog;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CatalogSearchTest {
    private final CatalogSearch search = new CatalogSearch();
    @Test void matchesIgnoringCase() {
        assertEquals(List.of("Notebook"), search.search(List.of("Notebook", "Pen"), " NOTE "));
    }
    @Test void emptyQueryReturnsAllNames() {
        assertEquals(List.of("Pen", "Book"), search.search(List.of("Pen", "Book"), ""));
    }
    @Test void missingQueryIsRejected() {
        assertThrows(NullPointerException.class, () -> search.search(List.of("Pen"), null));
    }
}
