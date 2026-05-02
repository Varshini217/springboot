package com.library.repository;

import com.library.entity.Author;
import com.library.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private BookRepository bookRepository;

    private Author author1;
    private Book book1;

    @BeforeEach
    void setUp() {
        author1 = new Author("Test Author", "Test Nationality", 1980, "test@test.com");
        entityManager.persist(author1);

        book1 = new Book("Test Book", "Fiction", 2023, 19.99, author1);
        entityManager.persist(book1);
        entityManager.flush();
    }

    @Test
    void testFindAllBooksWithAuthors() {
        // Act
        List<Book> books = bookRepository.findAllBooksWithAuthors();

        // Assert
        assertThat(books).isNotEmpty();
        assertThat(books.get(0).getAuthor()).isNotNull();
        assertThat(books.get(0).getAuthor().getName()).isEqualTo("Test Author");
    }
}
