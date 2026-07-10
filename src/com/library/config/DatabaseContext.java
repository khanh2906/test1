package com.library.config;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.library.model.Book;
import com.library.model.BorrowOrder;
import com.library.model.Penalty;
import com.library.model.User;

public class DatabaseContext {

    private static DatabaseContext instance;

    // Danh sách sách
    public Map<String, Book> books = new HashMap<>();

    // Danh sách người dùng
    public Map<String, User> users = new HashMap<>();

    // Danh sách phiếu mượn
    public List<BorrowOrder> orders = new ArrayList<>();

    // Danh sách phiếu phạt
    public List<Penalty> penalties = new ArrayList<>();

    private DatabaseContext() {

        seedBooks();

        seedUsers();

    }

    public static synchronized DatabaseContext getInstance() {

        if (instance == null) {

            instance = new DatabaseContext();

        }

        return instance;

    }

    // ==========================
    // DỮ LIỆU MẪU SÁCH
    // ==========================

    private void seedBooks() {

        books.put("B001",
                new Book(
                        "B001",
                        "Clean Code",
                        "Robert C. Martin",
                        "Programming",
                        "Prentice Hall",
                        2008,
                        5,
                        5,
                        "A1"));

        books.put("B002",
                new Book(
                        "B002",
                        "Design Patterns",
                        "Gang Of Four",
                        "Programming",
                        "Addison Wesley",
                        1994,
                        3,
                        3,
                        "A2"));

        books.put("B003",
                new Book(
                        "B003",
                        "Java Core",
                        "Cay Horstmann",
                        "Programming",
                        "Oracle Press",
                        2020,
                        6,
                        6,
                        "B1"));

        books.put("B004",
                new Book(
                        "B004",
                        "Spring Boot",
                        "Craig Walls",
                        "Programming",
                        "Manning",
                        2021,
                        4,
                        4,
                        "B2"));

        books.put("B005",
                new Book(
                        "B005",
                        "Database System",
                        "Silberschatz",
                        "Database",
                        "McGraw Hill",
                        2019,
                        8,
                        8,
                        "C1"));

    }

    // ==========================
    // DỮ LIỆU MẪU NGƯỜI DÙNG
    // ==========================

    private void seedUsers() {

        users.put("U001",
                new User(
                        "U001",
                        "Nguyen Van A",
                        "STUDENT",
                        "vana@gmail.com",
                        "0901111111",
                        "ACTIVE"));

        users.put("U002",
                new User(
                        "U002",
                        "Tran Thi B",
                        "TEACHER",
                        "tranb@gmail.com",
                        "0902222222",
                        "ACTIVE"));

        users.put("U003",
                new User(
                        "U003",
                        "Le Van C",
                        "STUDENT",
                        "levanc@gmail.com",
                        "0903333333",
                        "ACTIVE"));

        users.put("U004",
                new User(
                        "U004",
                        "Pham Thi D",
                        "TEACHER",
                        "phamd@gmail.com",
                        "0904444444",
                        "ACTIVE"));

        users.put("U005",
                new User(
                        "U005",
                        "Hoang Van E",
                        "STUDENT",
                        "hoange@gmail.com",
                        "0905555555",
                        "ACTIVE"));

    }

}