package com.library.repository;

import com.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Custom query: find author by name (case-insensitive)
    List<Author> findByNameContainingIgnoreCase(String name);

    // Custom query: find by nationality
    List<Author> findByNationality(String nationality);

    // Custom query: find author by email
    Optional<Author> findByEmail(String email);

    // Custom JPQL query: find authors who have published at least one book
    @Query("SELECT DISTINCT a FROM Author a WHERE SIZE(a.books) > 0")
    List<Author> findAuthorsWithBooks();
}
