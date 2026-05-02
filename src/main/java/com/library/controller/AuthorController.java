package com.library.controller;

import com.library.entity.Author;
import com.library.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    @Autowired
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // READ: List all authors
    @GetMapping
    public String listAuthors(Model model) {
        model.addAttribute("authors", authorService.getAllAuthors());
        model.addAttribute("pageTitle", "All Authors");
        return "authors/list";
    }

    // CREATE: Show add-author form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("author", new Author());
        model.addAttribute("pageTitle", "Add New Author");
        return "authors/form";
    }

    // CREATE: Handle form submission
    @PostMapping("/save")
    public String saveAuthor(@ModelAttribute Author author,
                             RedirectAttributes redirectAttrs) {
        try {
            // Integrity check: duplicate email
            if (author.getId() == null && authorService.emailExists(author.getEmail())) {
                redirectAttrs.addFlashAttribute("errorMessage",
                        "An author with email '" + author.getEmail() + "' already exists.");
                return "redirect:/authors/add";
            }
            authorService.saveAuthor(author);
            redirectAttrs.addFlashAttribute("successMessage", "Author saved successfully!");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("errorMessage",
                    "Error saving author: " + e.getMessage());
        }
        return "redirect:/authors";
    }

    // UPDATE: Show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttrs) {
        Optional<Author> author = authorService.getAuthorById(id);
        if (author.isEmpty()) {
            redirectAttrs.addFlashAttribute("errorMessage", "Author not found with ID: " + id);
            return "redirect:/authors";
        }
        model.addAttribute("author", author.get());
        model.addAttribute("pageTitle", "Edit Author");
        return "authors/form";
    }

    // UPDATE: Handle update submission
    @PostMapping("/update/{id}")
    public String updateAuthor(@PathVariable Long id,
                               @ModelAttribute Author author,
                               RedirectAttributes redirectAttrs) {
        try {
            authorService.updateAuthor(id, author);
            redirectAttrs.addFlashAttribute("successMessage", "Author updated successfully!");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("errorMessage",
                    "Error updating author: " + e.getMessage());
        }
        return "redirect:/authors";
    }

    // DELETE: Delete an author
    @GetMapping("/delete/{id}")
    public String deleteAuthor(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        try {
            authorService.deleteAuthor(id);
            redirectAttrs.addFlashAttribute("successMessage", "Author deleted successfully!");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("errorMessage",
                    "Cannot delete author — they may have books linked.");
        }
        return "redirect:/authors";
    }
}
