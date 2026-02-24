package com.cfs.Book_Api.controller;

import com.cfs.Book_Api.entity.Book;
import com.cfs.Book_Api.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
@RestController   // ye class HTTP request handle kregi , JSON response degi
@RequestMapping("/books")   // sare endpoints ka base url hoga: /books
public class BookController {

    private final BookService bookService;    //controller ko service chahiye - isliye reference bnaya

    //constructor injection - spring BookService ka object bnayga or yaha inject krega
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }    //abb controller service ko call kr skta h

    //1 get all books
    @GetMapping   // ye method GET request handle krega
    public ResponseEntity<List<Book>> getAllBooks() {           //ResposeEntity - ye ek wrapper h jo response + status code dono bhejne deta h
        return ResponseEntity.ok(bookService.getAllBooks());    //body me books + 200 OK status bhejega
    }

    //2 create book
    @PostMapping   // ye method POST request handle krega
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        Book saved = bookService.addBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);    //status = 201 CREATED
    }

    //3 get book by id
    @GetMapping("/{id}")    // mtlb url hoga - GET /books/1  , yha 1 id h
    public ResponseEntity<Book> getBookById (@PathVariable Long id) {         //url me jo num h voh id variable me aa jayga
        Book book = bookService.getBookById(id);

        if (book == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();   //404 (isme build() isliye lika kyoki ham keval status bhejre body me kuch ni bhejna)
        }

        return ResponseEntity.ok(book);
    }

    //4 update book
    @PutMapping("/{id}")    //ye full update krega
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book) {
        Book updated = bookService.updateBook(id,book);

        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(updated);      //200 OK + updated
    }

    //5 delete book
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook (@PathVariable Long id) {
        boolean deleted = bookService.deleteBook(id);

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.noContent().build();       //204 No Content
    }
}
