package ra.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.model.dto.request.BookDTO;
import ra.demo.model.dto.response.ApiDataResponse;
import ra.demo.model.entity.Book;
import ra.demo.service.BookService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Book>>> getBooks() {
        log.debug("GET api/v1/books không có tham số đâu vào");
        List<Book> books = bookService.getBooks();
        log.info("GET api/v1/books kết quả trả về: {}", books);
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách sách thành công!",
                books,
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Book>> getBookById(@PathVariable Long id) {
        log.debug("GET api/v1/books/{id} tham số đầu vào: {}", id);
        Book book = bookService.getBookById(id);
        log.info("GET api/v1/books/{id} kết quả trả về: {}", book);
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy thông tin sách thành công!",
                book,
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Book>> insertBook(@Valid @RequestBody BookDTO bookDTO) {
        log.debug("POST api/v1/books tham số đầu vào: {}", bookDTO);
        Book book = bookService.insertBook(bookDTO);
        log.info("POST api/v1/books kết quả trả về: {}", book);
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm mới sách thành công!",
                book,
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Book>> updateBook(@PathVariable Long id, @Valid @RequestBody BookDTO bookDTO) {
        log.debug("PUT api/v1/books tham số đầu vào: {}, {}", id, bookDTO.toString());
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật sách thành công!",
                bookService.updateBook(id, bookDTO),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Book>> updatePartialBook(@PathVariable Long id, @RequestBody BookDTO bookDTO) {
        log.debug("PATCH api/v1/books tham số đầu vào: {}, {}", id, bookDTO.toString());
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật sách thành công!",
                bookService.updatePartialBook(id, bookDTO),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Boolean>> deleteBook(@PathVariable Long id) {
        log.debug("DELETE api/v1/books tham số đầu vào: {}", id);
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Xóa thông tin sách thành công!",
                bookService.deleteBook(id),
                null,
                HttpStatus.NO_CONTENT
        ), HttpStatus.NOT_FOUND);
    }

}
