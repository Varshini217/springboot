package com.library.repository;

import com.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Custom query: find books by genre
    List<Book> findByGenre(String genre);

    // Custom query: find books by author ID
    List<Book> findByAuthorId(Long authorId);

    // Custom query: find books published after a given year
    List<Book> findByPublishedYearGreaterThan(int year);

    // Custom JPQL query with INNER JOIN between Book and Author
    @Query("SELECT b FROM Book b INNER JOIN b.author a WHERE a.nationality = :nationality")
    List<Book> findBooksByAuthorNationality(@Param("nationality") String nationality);

    // Native SQL INNER JOIN query - returns book title, genre, author name, nationality
    @Query(value = "SELECT b.title, b.genre, b.published_year, b.price, a.name AS author_name, a.nationality " +
                   "FROM books b INNER JOIN authors a ON b.author_id = a.id " +
                   "ORDER BY a.name, b.title", nativeQuery = true)
    List<Object[]> findAllBooksWithAuthorDetails();

    // Custom query performing an inner join to fetch all books with their authors
    @Query("SELECT b FROM Book b INNER JOIN FETCH b.author")
    List<Book> findAllBooksWithAuthors();
}
