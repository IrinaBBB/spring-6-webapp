package guru.springframework.spring6webapp.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

@SpringBootTest
class BookControllerTest {

    @Autowired
    BookController bookController;

    @Test
    void testGetBooks() {

        // Create fake model
        Model model = mock(Model.class);

        // Call controller method
        String viewName =
                bookController.getBooks(model);

        // Verify returned view name
        assertEquals(
                "books",
                viewName
        );

        // Verify model received books attribute
        verify(model).addAttribute(
                eq("books"),
                any()
        );
    }
}