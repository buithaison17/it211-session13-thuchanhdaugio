package ra.demo;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ra.demo.controller.BookController;
import ra.demo.exception.BookNotFound;
import ra.demo.model.entity.Book;
import ra.demo.service.BookService;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BookController.class)
class BookControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookService bookService;

    @Test
    public void testGetBooks() throws Exception {
        Book book1 = new Book(1L, "Book1", "Author1", "Category1", 10);
        Book book2 = new Book(2L, "Book2", "Author2", "Category2", 20);
        List<Book> books = Arrays.asList(book1, book2);

        Mockito.when(bookService.getBooks()).thenReturn(books);

        mockMvc.perform(get("/api/v1/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].id", is(book1.getId().intValue())))
                .andExpect(jsonPath("$.data[1].id", is(book2.getId().intValue())));
    }


    @Test
    public void testGetBookByIdFound() throws Exception {
        Book book = new Book(1L, "Book1", "Author1", "Category1", 10);

        Mockito.when(bookService.getBookById(1L)).thenReturn(book);

        mockMvc.perform(get("/api/v1/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.title", is("Book1")))
                .andExpect(jsonPath("$.author", is("Author1")))
                .andExpect(jsonPath("$.category", is("Category1")));
    }

    @Test
    public void testGetBookByIdNotFound() throws Exception {
        Mockito.doThrow(new BookNotFound("Book not found")).when(bookService).getBookById(3L);
        mockMvc.perform(get("/api/v1/books/3"))
                .andExpect(status().isNotFound());
    }
}