package com.coursera.library.controller;

import com.coursera.library.entity.Author;
import com.coursera.library.entity.Book;
import com.coursera.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;

@Controller
@RequestMapping("/")
public class LibraryController {

    private final LibraryService libraryService;

    @Autowired
    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping
    public String listBooks(Model model) {
        List<Book> books = libraryService.getAllBooksWithAuthors();
        model.addAttribute("books", books);
        return "list-books";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        Book book = new Book();
        List<Author> authors = libraryService.getAllAuthors();
        model.addAttribute("book", book);
        model.addAttribute("authors", authors);
        return "add-book";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute("book") Book book, Model model) {
        try {
            libraryService.saveBook(book);
            return "redirect:/";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "Data integrity violation. Please check the entered data.");
            model.addAttribute("authors", libraryService.getAllAuthors());
            return "add-book";
        } catch (Exception e) {
            model.addAttribute("error", "An error occurred while saving the book.");
            model.addAttribute("authors", libraryService.getAllAuthors());
            return "add-book";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Book book = libraryService.getBookById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book Id:" + id));
        List<Author> authors = libraryService.getAllAuthors();
        model.addAttribute("book", book);
        model.addAttribute("authors", authors);
        return "edit-book";
    }

    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable("id") Long id, @ModelAttribute("book") Book book, Model model) {
        try {
            book.setId(id);
            libraryService.saveBook(book);
            return "redirect:/";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "Data integrity violation. Please check the entered data.");
            model.addAttribute("authors", libraryService.getAllAuthors());
            return "edit-book";
        } catch (Exception e) {
            model.addAttribute("error", "An error occurred while updating the book.");
            model.addAttribute("authors", libraryService.getAllAuthors());
            return "edit-book";
        }
    }
}
