package com.library.controller;

import com.library.entity.Book;
import com.library.entity.Author;
import com.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // READ: List all books with author details (INNER JOIN)
    @GetMapping
    public String listBooks(Model model) {
        // Returns data from INNER JOIN query
        List<Book> booksWithAuthors = bookService.getAllBooksWithAuthors();
        model.addAttribute("books", booksWithAuthors);
        model.addAttribute("pageTitle", "All Books");
        return "books/list";
    }

    // CREATE: Show add-book form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", bookService.getAllAuthors());
        model.addAttribute("pageTitle", "Add New Book");
        return "books/form";
    }

    // CREATE: Handle form submission
    @PostMapping("/save")
    public String saveBook(@ModelAttribute Book book,
                           @RequestParam("authorId") Long authorId,
                           RedirectAttributes redirectAttrs) {
        try {
            Author author = bookService.getAllAuthors().stream()
                    .filter(a -> a.getId().equals(authorId))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Author not found"));
            book.setAuthor(author);
            bookService.saveBook(book);
            redirectAttrs.addFlashAttribute("successMessage", "Book saved successfully!");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("errorMessage",
                    "Error saving book: " + e.getMessage());
        }
        return "redirect:/books";
    }

    // UPDATE: Show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttrs) {
        Optional<Book> book = bookService.getBookById(id);
        if (book.isEmpty()) {
            redirectAttrs.addFlashAttribute("errorMessage", "Book not found with ID: " + id);
            return "redirect:/books";
        }
        model.addAttribute("book", book.get());
        model.addAttribute("authors", bookService.getAllAuthors());
        model.addAttribute("pageTitle", "Edit Book");
        return "books/form";
    }

    // UPDATE: Handle update submission
    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable Long id,
                             @ModelAttribute Book book,
                             @RequestParam("authorId") Long authorId,
                             RedirectAttributes redirectAttrs) {
        try {
            Author author = bookService.getAllAuthors().stream()
                    .filter(a -> a.getId().equals(authorId))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Author not found"));
            book.setAuthor(author);
            bookService.updateBook(id, book);
            redirectAttrs.addFlashAttribute("successMessage", "Book updated successfully!");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("errorMessage",
                    "Error updating book: " + e.getMessage());
        }
        return "redirect:/books";
    }

    // DELETE: Delete a book
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        try {
            bookService.deleteBook(id);
            redirectAttrs.addFlashAttribute("successMessage", "Book deleted successfully!");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("errorMessage",
                    "Error deleting book: " + e.getMessage());
        }
        return "redirect:/books";
    }
}
