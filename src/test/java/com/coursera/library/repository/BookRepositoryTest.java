package com.coursera.library.repository;

import com.coursera.library.entity.Author;
import com.coursera.library.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    public void testFindAllBooksWithAuthors() {
        // Given
        Author author = new Author("Test Author", "test@example.com");
        authorRepository.save(author);

        Book book = new Book("Test Book", 2023, author);
        bookRepository.save(book);

        // When
        List<Book> books = bookRepository.findAllBooksWithAuthors();

        // Then
        assertThat(books).isNotEmpty();
        boolean found = books.stream()
                .anyMatch(b -> b.getTitle().equals("Test Book") && b.getAuthor().getName().equals("Test Author"));
        assertThat(found).isTrue();
    }
}
