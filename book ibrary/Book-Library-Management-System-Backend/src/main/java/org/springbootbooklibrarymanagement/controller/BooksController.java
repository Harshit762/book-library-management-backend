package org.springbootbooklibrarymanagement.controller;

import org.springbootbooklibrarymanagement.entity.Books;
import org.springbootbooklibrarymanagement.entity.ResponseStructure;
import org.springbootbooklibrarymanagement.service.BooksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BooksController {

    @Autowired
    private BooksService booksService;

    // Add book
    @PostMapping
    public ResponseEntity<ResponseStructure<Books>> addBook(@RequestBody Books books) {
        return booksService.addBooks(books);
    }

    // Get all books
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Books>>> getAllBooks() {
        return booksService.getAllBooks();
    }

    // Get book by id
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Books>> getBookById(@PathVariable int id) {
        return booksService.getBookById(id);
    }

    // Update book by id
    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Books>> updateBook(@RequestBody Books books, @PathVariable int id) {
        return booksService.updateBooksById(books, id);
    }

    // Delete book by id
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteBook(@PathVariable int id) {
        return booksService.deleteById(id);
    }
}



