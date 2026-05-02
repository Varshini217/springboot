package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookService bookService;

    private Book book;
    private Author author;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        author = new Author("Test Author", "Nationality", 1990, "email@email.com");
        author.setId(1L);
        
        book = new Book("Test Book", "Genre", 2023, 20.0, author);
        book.setId(1L);
    }

    @Test
    void testSaveBook() {
        when(bookRepository.save(any(Book.class))).thenReturn(book);
        Book saved = bookService.saveBook(book);
        assertThat(saved).isNotNull();
        assertThat(saved.getTitle()).isEqualTo("Test Book");
    }

    @Test
    void testUpdateBook() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        Book updatedInfo = new Book("Updated Title", "Genre", 2023, 20.0, author);
        Book updated = bookService.updateBook(1L, updatedInfo);

        assertThat(updated.getTitle()).isEqualTo("Updated Title");
        verify(bookRepository, times(1)).save(book);
    }

    @Test
    void testGetAllBooksWithAuthors() {
        when(bookRepository.findAllBooksWithAuthors()).thenReturn(Arrays.asList(book));
        List<Book> books = bookService.getAllBooksWithAuthors();
        assertThat(books).hasSize(1);
        assertThat(books.get(0).getAuthor().getName()).isEqualTo("Test Author");
    }
}
