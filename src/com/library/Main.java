package com.library;

import java.time.LocalDate;

import com.library.facade.LibraryFacade;

public class Main {

    public static void main(String[] args) {

        LibraryFacade library =
                new LibraryFacade();

        System.out.println("===== KỊCH BẢN 1 =====");

        library.borrowBook(
                "U001",
                "B002",
                7);

        LocalDate tenDaysLater =
                LocalDate.now().plusDays(10);

        library.returnBook(
                "U001",
                "B002",
                tenDaysLater);

        System.out.println();

        System.out.println("===== KỊCH BẢN 2 =====");

        library.borrowBook(
                "U002",
                "B002",
                7);

        library.returnBook(
                "U002",
                "B002",
                tenDaysLater);

    }

}