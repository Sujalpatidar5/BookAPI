package com.cfs.Book_Api.service;

import com.cfs.Book_Api.entity.Book;
import org.springframework.stereotype.Service;
import java.util.*;

@Service   // spring ko bolta hai iss class ka object bna or manage kr
public class BookService {

    //temporary storage
    private Map<Long, Book> bookDb = new HashMap<>();

    //auto ID generator
    private Long idCounter = 1L;

    //Add Book
    public Book addBook (Book book) {
        book.setId(idCounter);          //set id to new book added
        bookDb.put(idCounter, book);    //save in map
        idCounter++;                    //increment id
        return book;                    //return saved book to controller
    }

    //Get All Books
    public List<Book> getAllBooks () {
        return new ArrayList<>(bookDb.values());    //map ke sare book objects
    }

    //Get Book by ID
    public Book getBookById (Long id) {
        return bookDb.get(id);    //map me key id , id exist krti ko direct book mil jaygi, else null milega
    }

    //Update Book
    public Book updateBook (long id , Book book) {
        Book existing = bookDb.get(id);

        if (existing == null) {
            return null;
        }

        book.setId(id);    //ensure id same rahe
        bookDb.put(id, book);
        return book;
    }

    //Delete Book
    public boolean deleteBook (Long id) {
        Book removed = bookDb.remove(id);

        return removed != null;    //return true if id exists and removed, else false
    }
}
