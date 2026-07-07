package com.library.config;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.library.model.Book;
import com.library.model.BorrowOrder;
import com.library.model.User;

public class DatabaseContext {

    private static DatabaseContext instance;

    public Map<String, Book> books = new HashMap<>();
    public Map<String, User> users = new HashMap<>();
    public List<BorrowOrder> orders = new ArrayList<>();

    private DatabaseContext() {

        books.put("B001",
                new Book("B001", "Clean Code", "Robert C. Martin", 3));

        books.put("B002",
                new Book("B002", "Design Patterns", "Gang of Four", 1));

        users.put("U001",
                new User("U001", "Nguyen Van A", "STUDENT"));

        users.put("U002",
                new User("U002", "Tran Thi B", "TEACHER"));
    }

    public static synchronized DatabaseContext getInstance() {

        if (instance == null) {
            instance = new DatabaseContext();
        }

        return instance;
    }

}