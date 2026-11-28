package org.example.Repository;

import java.util.List;

public interface BookReservationRepository {
    public boolean reserveBook(String userId, String bookId);

    public boolean checkIfAlreadyReserved(String userId, String bookId);

    public boolean checkIfCopyExists(String bookId);
}
