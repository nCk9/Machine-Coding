package org.example;

public abstract class Book {
    private String isbn;
    private String title;
    private String author;
    private int numberOfPages;
    private String description;
    private int totalQuantity;
    private final int remainingQuantity;

    Book(String isbn, String title, String author, int numberOfPages, String description, int totalQuantity){
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.numberOfPages = numberOfPages;
        this.description = description;
        this.totalQuantity = totalQuantity;
        this.remainingQuantity = totalQuantity;
    }

    public void updateQuantities(){

    }

    public int getCurrentQuantity(){
        return this.remainingQuantity;
    }
}
