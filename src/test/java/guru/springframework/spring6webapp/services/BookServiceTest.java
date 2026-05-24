package guru.springframework.spring6webapp.services;

import guru.springframework.spring6webapp.domain.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BookServiceTest {

    @Autowired
    BookService bookService;

    @Test
    void testFindAll() {

        Iterable<Book> books = bookService.findAll();

        assertNotNull(books);
    }
}