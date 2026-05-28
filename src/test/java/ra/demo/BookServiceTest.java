package ra.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import ra.demo.exception.BookNotFound;
import ra.demo.model.entity.Book;
import ra.demo.repository.BookResporitory;
import ra.demo.service.impl.BookServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {
    @Mock
    private BookResporitory bookResporitory;

    @InjectMocks
    private BookServiceImpl bookService;

    private Book book1;
    private Book book2;

    @BeforeEach
    void setup() {
        book1 = Book.builder().id(1L).title("Learning Java").author("John Doe").category("Computer Science").quantity(10).build();
        book2 = Book.builder().id(2L).title("Learning Spring").author("Jane Doe").category("Computer Science").quantity(20).build();
    }

    @Test
    void getAllBooks_returnList() {
        Mockito.when(bookResporitory.findAll()).thenReturn(List.of(book1, book2));
        var books = bookService.getBooks();
        assertEquals(2, books.size());
    }

    @Test
    void getBookById_returnBook() {
        Mockito.when(bookResporitory.findById(1L)).thenReturn(Optional.of(book1));
        Book foundBook = bookService.getBookById(1L);
        assertNotNull(foundBook);
        assertEquals(1L, foundBook.getId());
        assertEquals("Learning Java", foundBook.getTitle());
    }

    @Test
    void getBookById_notFound() {
        Mockito.when(bookResporitory.findById(3L)).thenReturn(Optional.empty());
        assertThrows(BookNotFound.class, () -> bookService.getBookById(3L));
    }
}
