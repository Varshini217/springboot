package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    private Author author1;
    private Author author2;

    @BeforeEach
    void setUp() {
        author1 = new Author("George Orwell", "British", 1903, "gorwell@test.com");
        author1.setId(1L);

        author2 = new Author("Mark Twain", "American", 1835, "mtwain@test.com");
        author2.setId(2L);
    }

    @Test
    void testGetAllAuthors() {
        when(authorRepository.findAll()).thenReturn(Arrays.asList(author1, author2));

        List<Author> result = authorService.getAllAuthors();

        assertEquals(2, result.size());
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    void testGetAuthorById_Found() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author1));

        Optional<Author> result = authorService.getAuthorById(1L);

        assertTrue(result.isPresent());
        assertEquals("George Orwell", result.get().getName());
    }

    @Test
    void testGetAuthorById_NotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Author> result = authorService.getAuthorById(99L);

        assertFalse(result.isPresent());
    }

    @Test
    void testSaveAuthor() {
        when(authorRepository.save(any(Author.class))).thenReturn(author1);

        Author saved = authorService.saveAuthor(author1);

        assertNotNull(saved);
        assertEquals("George Orwell", saved.getName());
        verify(authorRepository, times(1)).save(author1);
    }

    @Test
    void testUpdateAuthor_Success() {
        Author updated = new Author("George Orwell Updated", "Scottish", 1903, "gorwell2@test.com");

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author1));
        when(authorRepository.save(any(Author.class))).thenAnswer(inv -> inv.getArgument(0));

        Author result = authorService.updateAuthor(1L, updated);

        assertEquals("George Orwell Updated", result.getName());
        assertEquals("Scottish", result.getNationality());
        verify(authorRepository).save(author1);
    }

    @Test
    void testUpdateAuthor_NotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () ->
                authorService.updateAuthor(99L, new Author()));
    }

    @Test
    void testDeleteAuthor() {
        doNothing().when(authorRepository).deleteById(1L);

        authorService.deleteAuthor(1L);

        verify(authorRepository, times(1)).deleteById(1L);
    }

    @Test
    void testEmailExists_True() {
        when(authorRepository.findByEmail("gorwell@test.com"))
                .thenReturn(Optional.of(author1));

        assertTrue(authorService.emailExists("gorwell@test.com"));
    }

    @Test
    void testEmailExists_False() {
        when(authorRepository.findByEmail("nobody@test.com"))
                .thenReturn(Optional.empty());

        assertFalse(authorService.emailExists("nobody@test.com"));
    }
}
