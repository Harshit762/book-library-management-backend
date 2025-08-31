package org.springbootbooklibrarymanagement.service;

import java.util.List;

import org.springbootbooklibrarymanagement.dao.BooksDao;
import org.springbootbooklibrarymanagement.entity.Books;
import org.springbootbooklibrarymanagement.entity.ResponseStructure;
import org.springbootbooklibrarymanagement.exception.BooksNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class BooksService {

    @Autowired
    private BooksDao booksDao;

    // Add book
    public ResponseEntity<ResponseStructure<Books>> addBooks(Books books) {
        Books saved = booksDao.addBooks(books);

        ResponseStructure<Books> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.CREATED.value());
        structure.setMessage("Book saved successfully");
        structure.setData(saved);

        return new ResponseEntity<>(structure, HttpStatus.CREATED);
    }

    // Get all books
    public ResponseEntity<ResponseStructure<List<Books>>> getAllBooks() {
        List<Books> list = booksDao.getAllBooks();

        ResponseStructure<List<Books>> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("List of all books");
        structure.setData(list);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }

    // Get book by id
    public ResponseEntity<ResponseStructure<Books>> getBookById(int id) {
        Books book = booksDao.getBookById(id)
                .orElseThrow(() -> new BooksNotFoundException("Book not found with id: " + id));

        ResponseStructure<Books> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Book found successfully");
        structure.setData(book);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }

    // Update book
    public ResponseEntity<ResponseStructure<Books>> updateBooksById(Books updatedBook, int id) {
        Books existingBook = booksDao.getBookById(id)
                .orElseThrow(() -> new BooksNotFoundException("Book not found with id: " + id));

        if (updatedBook.getTitle() != null) existingBook.setTitle(updatedBook.getTitle());
        if (updatedBook.getAuthor() != null) existingBook.setAuthor(updatedBook.getAuthor());
        if (updatedBook.getPublisher() != null) existingBook.setPublisher(updatedBook.getPublisher());
        if (updatedBook.getCategory() != null) existingBook.setCategory(updatedBook.getCategory());
        if (updatedBook.getIsbn() != null) existingBook.setIsbn(updatedBook.getIsbn());
        if (updatedBook.getPublishedDate() != null) existingBook.setPublishedDate(updatedBook.getPublishedDate());
        if (updatedBook.getTotalCopies() != 0) existingBook.setTotalCopies(updatedBook.getTotalCopies());
        if (updatedBook.getAvalaibleCopies() != 0) existingBook.setAvalaibleCopies(updatedBook.getAvalaibleCopies());

        Books saved = booksDao.updateBookById(existingBook);

        ResponseStructure<Books> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Book updated successfully");
        structure.setData(saved);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }

    // Delete book
    public ResponseEntity<ResponseStructure<String>> deleteById(int id) {
        boolean deleted = booksDao.deleteById(id);

        if (!deleted) {
            throw new BooksNotFoundException("Book not found with id: " + id);
        }

        ResponseStructure<String> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Book deleted successfully");
        structure.setData("Deleted book with id: " + id);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }
}






