package org.example.Repository;

import org.example.Book;
import org.example.BookItem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryBookInventory implements BookInventory{
    private final Map<String, Book> books; //isbn, Book
    private Map<String, BookItem> bookItems; //barcode, BookItem
    private Map<String, List<String>> bookMap; //isbn, lis<barcodes>
    private Map<String, List<Book>> authorBookMap;

    public InMemoryBookInventory(){
        books = new HashMap<>();
    }

    @Override
    public boolean addBook(Book book){
        return true;
    }

    @Override
    public List<Book> searchBookByAuthor(String author){
        return new ArrayList<>();
    }

    @Override
    public List<Book> searchBookByTitle(String title){
        return new ArrayList<>();
    }

    @Override
    public boolean removeBook(String bookId) {
        return true;
    }

    @Override
    public int getCurrentQuantity(String bookId){
        Book book = books.get(bookId); //bookId & isbn are same thing
        return book.getCurrentQuantity();
    }

}
