package org.example.Repository;

public class RepositoryFactory {

    public UserRepository createRepository(String repoType) throws Exception {
        if(repoType.equals("IN_MEMORY_USER_REPO"))
            return new InMemoryUserRepository();
        throw new Exception("Invalid repo!");
    }

    public BookInventory createInventory (String repoType) throws Exception {
        if(repoType.equals("IN_MEMORY_BOOK_INVENTORY"))
            return new InMemoryBookInventory();
        throw new Exception("Invalid repo!");
    }

    public BookReservationRepository createReservationRepository(String type) throws Exception {
        if(type.equals("IN_MEMORY_RESERVATION_REPO"))
            return new InMemoryBookReservationRepository();
        throw new Exception("invalid repo");
    }

//    throw new Exception("Invalid repo!");
}
