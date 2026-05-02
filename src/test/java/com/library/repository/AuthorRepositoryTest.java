package com.library.repository;

import com.library.entity.Author;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    private Author testAuthor;

    @BeforeEach
    void setUp() {
        authorRepository.deleteAll();
        testAuthor = authorRepository.save(
                new Author("George Orwell", "British", 1903, "gorwell@test.com")
        );
        authorRepository.save(new Author("Mark Twain", "American", 1835, "mtwain@test.com"));
    }

    @Test
    void testFindAll() {
        List<Author> authors = authorRepository.findAll();
        assertEquals(2, authors.size());
    }

    @Test
    void testFindById() {
        Optional<Author> found = authorRepository.findById(testAuthor.getId());
        assertTrue(found.isPresent());
        assertEquals("George Orwell", found.get().getName());
    }

    @Test
    void testSaveAuthor() {
        Author newAuthor = new Author("Leo Tolstoy", "Russian", 1828, "ltolstoy@test.com");
        Author saved = authorRepository.save(newAuthor);
        assertNotNull(saved.getId());
        assertEquals("Leo Tolstoy", saved.getName());
    }

    @Test
    void testFindByNameContainingIgnoreCase() {
        List<Author> results = authorRepository.findByNameContainingIgnoreCase("george");
        assertEquals(1, results.size());
        assertEquals("George Orwell", results.get(0).getName());
    }

    @Test
    void testFindByNationality() {
        List<Author> british = authorRepository.findByNationality("British");
        assertEquals(1, british.size());
        assertEquals("British", british.get(0).getNationality());
    }

    @Test
    void testFindByEmail() {
        Optional<Author> found = authorRepository.findByEmail("gorwell@test.com");
        assertTrue(found.isPresent());
        assertEquals("George Orwell", found.get().getName());
    }

    @Test
    void testFindByEmailNotExists() {
        Optional<Author> found = authorRepository.findByEmail("nobody@test.com");
        assertFalse(found.isPresent());
    }

    @Test
    void testUpdateAuthor() {
        testAuthor.setNationality("Scottish");
        Author updated = authorRepository.save(testAuthor);
        assertEquals("Scottish", updated.getNationality());
    }

    @Test
    void testDeleteAuthor() {
        authorRepository.deleteById(testAuthor.getId());
        Optional<Author> deleted = authorRepository.findById(testAuthor.getId());
        assertFalse(deleted.isPresent());
    }
}
