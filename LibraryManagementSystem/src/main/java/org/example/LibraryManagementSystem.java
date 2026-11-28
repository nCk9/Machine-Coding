package org.example;

import org.example.Repository.BookInventory;
import org.example.Repository.BookReservationRepository;
import org.example.Repository.RepositoryFactory;
import org.example.Repository.UserRepository;
import org.example.service.BookReservationService;
import org.example.service.BookSearchService;

import java.util.List;
import java.util.Map;

//the orchestrator
public class LibraryManagementSystem {

    private BookSearchService bookSearchService;
    private UserRepository userRepository;
    private BookInventory  bookInventory;
    private RepositoryFactory repositoryFactory;
    private BookReservationService bookReservationService;
    private BookReservationRepository bookReservationRepository;
    public LibraryManagementSystem() throws Exception {
        this.repositoryFactory = new RepositoryFactory();
        this.userRepository = repositoryFactory.createRepository("IN_MEMORY_USER_REPO");
        this.bookInventory = repositoryFactory.createInventory("IN_MEMORY_BOOK_INVENTORY");
        this.bookSearchService = new BookSearchService(bookInventory);
        this.bookReservationRepository = repositoryFactory.createReservationRepository("IN_MEMORY_RESERVATION_REPO");
        this.bookReservationService = new BookReservationService(bookReservationRepository);

    }

    public List<Book> searchBookFrom(String title){
        return bookSearchService.searchBookByTitle(title);
    }

    public List<Book> searchBookByAuthor(String author){
        return bookSearchService.searchBookByAuthor(author);
    }

    public boolean reserveBook(String userId, String bookId){
        return bookReservationService.reserveBook(userId, bookId);
    }

}


