package com.example.librarycatalogue;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.example.librarycatalogue.data.sample.SampleBookData;
import com.example.librarycatalogue.model.Book;

import org.junit.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SampleBookDataTest {
    @Test
    public void sampleBooksHaveUniqueIdsCoversAndCompleteCatalogueFields() {
        List<Book> books = SampleBookData.getBooks();
        Set<Integer> ids = new HashSet<>();
        Set<Integer> covers = new HashSet<>();
        Set<String> categories = new HashSet<>();

        assertTrue("Expected at least 15 sample books", books.size() >= 15);
        for (Book book : books) {
            assertTrue("Book IDs must be unique", ids.add(book.getId()));
            assertTrue("Each book must have a local cover resource", book.getCoverImage() != 0);
            assertTrue("Cover resources should be distinct", covers.add(book.getCoverImage()));
            assertFalse(book.getTitle().trim().isEmpty());
            assertFalse(book.getAuthor().trim().isEmpty());
            assertFalse(book.getCategory().trim().isEmpty());
            assertFalse(book.getDescription().trim().isEmpty());
            categories.add(book.getCategory());
        }

        assertTrue(categories.contains("Computer Science"));
        assertTrue(categories.contains("Programming"));
        assertTrue(categories.contains("Mathematics"));
        assertTrue(categories.contains("Networking"));
        assertTrue(categories.contains("Database"));
        assertTrue(categories.contains("Artificial Intelligence"));
        assertTrue(categories.contains("Engineering"));
    }

    @Test
    public void sampleBookDataReturnsAnIndependentList() {
        List<Book> first = SampleBookData.getBooks();
        List<Book> second = SampleBookData.getBooks();
        int expectedSize = second.size();
        first.clear();

        assertEquals(expectedSize, second.size());
    }
}
