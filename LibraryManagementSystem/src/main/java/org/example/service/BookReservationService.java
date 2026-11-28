package org.example.service;


import org.example.Repository.BookReservationRepository;

public class BookReservationService {
    private final BookReservationRepository bookReservationRepository;

    public BookReservationService(BookReservationRepository bookReservationRepository){
        this.bookReservationRepository = bookReservationRepository;
    }

    public boolean reserveBook(String userId, String bookId){
        //does the user already have a copy of the same book?
        if(bookReservationRepository.checkIfAlreadyReserved(userId, bookId)) {
            System.out.println("User already has a copy of the book!");
            return false;
        }
        //check if a copy of that book exists?
        if(!bookReservationRepository.checkIfCopyExists(bookId)){
            System.out.println("This book is currently unavailable");
            return false;
        }

        bookReservationRepository.reserveBook(userId, bookId);
        return true;
    }
}
