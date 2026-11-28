package org.example.service;

import org.example.Book;
import org.example.Repository.BookInventory;

import java.util.List;

public class BookSearchService {
    private BookInventory bookInventory;

    public BookSearchService(BookInventory inventory){
        bookInventory = inventory;
    }

    public List<Book> searchBookByTitle(String title){
        return bookInventory.searchBookByTitle(title);
    }

    public List<Book> searchBookByAuthor(String author){
        return bookInventory.searchBookByAuthor(author);
    }
}
