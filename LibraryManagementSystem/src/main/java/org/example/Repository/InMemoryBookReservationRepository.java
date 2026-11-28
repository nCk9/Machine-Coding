package org.example.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryBookReservationRepository implements BookReservationRepository{

    private final Map<String, List<String>> currentReservedBooks; //userId, bookId
    private Map<String, String> userReservations; //userId, List<reservationId>
    private BookInventory bookInventory;
    public InMemoryBookReservationRepository(){
        currentReservedBooks = new HashMap<>();
    }

    @Override
    public boolean reserveBook(String userId, String bookId){
        if(!currentReservedBooks.containsKey(userId))
            currentReservedBooks.put(userId,  new ArrayList<>());
        currentReservedBooks.get(userId).add(bookId);
        return true;
    }

    @Override
    public boolean checkIfAlreadyReserved(String userId, String bookId){ //we only give one copy of a book to a user
        return currentReservedBooks.get(userId).contains(bookId);
    }

    public boolean checkIfCopyExists(String bookId){
        return bookInventory.getCurrentQuantity(bookId) > 0;
    }
}
