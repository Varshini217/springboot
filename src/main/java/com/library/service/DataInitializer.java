package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    @Override
    public void run(String... args) throws Exception {
        // Create 10 Authors
        Author a1 = authorRepository.save(new Author("George Orwell", "British", 1903, "gorwell@books.com"));
        Author a2 = authorRepository.save(new Author("J.K. Rowling", "British", 1965, "jkrowling@books.com"));
        Author a3 = authorRepository.save(new Author("Mark Twain", "American", 1835, "mtwain@books.com"));
        Author a4 = authorRepository.save(new Author("Leo Tolstoy", "Russian", 1828, "ltolstoy@books.com"));
        Author a5 = authorRepository.save(new Author("Agatha Christie", "British", 1890, "achristie@books.com"));
        Author a6 = authorRepository.save(new Author("Ernest Hemingway", "American", 1899, "ehemingway@books.com"));
        Author a7 = authorRepository.save(new Author("Franz Kafka", "Czech", 1883, "fkafka@books.com"));
        Author a8 = authorRepository.save(new Author("Virginia Woolf", "British", 1882, "vwoolf@books.com"));
        Author a9 = authorRepository.save(new Author("Gabriel Garcia Marquez", "Colombian", 1927, "gmarquez@books.com"));
        Author a10 = authorRepository.save(new Author("Fyodor Dostoevsky", "Russian", 1821, "fdostoevsky@books.com"));

        // Create 10 Books
        bookRepository.save(new Book("1984", "Dystopian Fiction", 1949, 9.99, a1));
        bookRepository.save(new Book("Animal Farm", "Political Satire", 1945, 7.99, a1));
        bookRepository.save(new Book("Harry Potter and the Philosopher's Stone", "Fantasy", 1997, 12.99, a2));
        bookRepository.save(new Book("The Adventures of Tom Sawyer", "Adventure", 1876, 8.49, a3));
        bookRepository.save(new Book("War and Peace", "Historical Fiction", 1869, 14.99, a4));
        bookRepository.save(new Book("Murder on the Orient Express", "Mystery", 1934, 9.49, a5));
        bookRepository.save(new Book("The Old Man and the Sea", "Literary Fiction", 1952, 8.99, a6));
        bookRepository.save(new Book("The Metamorphosis", "Absurdist Fiction", 1915, 6.99, a7));
        bookRepository.save(new Book("One Hundred Years of Solitude", "Magical Realism", 1967, 11.99, a9));
        bookRepository.save(new Book("Crime and Punishment", "Psychological Fiction", 1866, 10.99, a10));

        System.out.println("✅ Sample data loaded: 10 Authors and 10 Books inserted.");
    }
}
