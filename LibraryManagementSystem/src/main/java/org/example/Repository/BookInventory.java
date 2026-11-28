package org.example.Repository;

import org.example.Book;

import java.util.List;

public interface BookInventory {

    public List<Book> searchBookByTitle(String title);

    public List<Book> searchBookByAuthor(String author);

    public boolean addBook(Book book);

    public boolean removeBook(String bookId);

    public int getCurrentQuantity(String bookId);
}
