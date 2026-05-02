package com.coursera.library.service;

import com.coursera.library.entity.Author;
import com.coursera.library.entity.Book;
import com.coursera.library.repository.AuthorRepository;
import com.coursera.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LibraryServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private LibraryService libraryService;

    private Author author;
    private Book book;

    @BeforeEach
    void setUp() {
        author = new Author("Test Author", "test@test.com");
        author.setId(1L);

        book = new Book("Test Book", 2023, author);
        book.setId(1L);
    }

    @Test
    void getAllBooksWithAuthors() {
        when(bookRepository.findAllBooksWithAuthors()).thenReturn(Arrays.asList(book));

        List<Book> books = libraryService.getAllBooksWithAuthors();

        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("Test Book");
    }

    @Test
    void getBookById() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Optional<Book> foundBook = libraryService.getBookById(1L);

        assertThat(foundBook).isPresent();
        assertThat(foundBook.get().getTitle()).isEqualTo("Test Book");
    }

    @Test
    void saveBook() {
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        Book savedBook = libraryService.saveBook(book);

        assertThat(savedBook.getTitle()).isEqualTo("Test Book");
        verify(bookRepository, times(1)).save(book);
    }
}
