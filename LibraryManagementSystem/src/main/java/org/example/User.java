package org.example;

import java.util.List;

public abstract class User {
    private String name;
    private int age;
    private MemberType memberType;
    private boolean isBanned;
    List<String> books;

    public User(String name, int age, MemberType type){
        this.name = name;
        this.age = age;
        this.memberType = type;
    }

    public List<String> getCurrentBurrowedBooks(){
        return books;
    }

    public void addBook(String bookId){
        books.add(bookId);
    }

    public boolean getIsBanned(){
        return isBanned;
    }

    public void setIsBanned(boolean isBanned){
        this.isBanned = isBanned;
    }
}
