package org.example;

import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("*****Welcome To **** \n Library Management System ");
        Path dataPath = Path.of("data", "books.csv");
        LibraryOperations library = new LibraryOperations(dataPath);
        try {
            library.load(); //loads the csv file
        } catch (Exception e) {
            System.err.println("Could not load data.");
        }
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> addBookFlow(library);
                case 2 -> listAllFlow(library);
                case 3 -> searchFlow(library);
                case 4 -> issueFlow(library);
                case 5 -> returnFlow(library);
                case 6 -> removeFlow(library);
                case 7 -> listAvailableFlow(library);
                case 0 -> running = false;
                default -> System.out.println("Invalid choice.");
            }
            try { library.save(); }
            catch (Exception e) { System.err.println("Error saving data."); }
        }
        System.out.println("****** Thanks for using the system ******");
    }
    private static void printMenu() {
        System.out.println("\n1. Add a Book\n2. List All Books in library\n3. Search for the book you wants\n" +
                "4. Issue the Book\n5. Return the Book\n6. Remove the Book from list\n7. List ALL Available Books\n" +
                "0. Exit from the system");
    }
    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
            }
        }
    }
    private static void addBookFlow(LibraryOperations library) {
        System.out.print("Enter Book title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter Book author: ");
        String author = scanner.nextLine().trim();
        var book = library.addBook(title, author);
        System.out.println("Successfully Added the book to the list: " + book);
    }
    private static void listAllFlow(LibraryOperations library) {
        List<BooksData> books = library.listAll();
        books.forEach(System.out::println);
    }
    private static void listAvailableFlow(LibraryOperations library) {
        List<BooksData> books = library.listAvailable();
        books.forEach(System.out::println);
    }
    private static void searchFlow(LibraryOperations library) {
        System.out.print("Enter search query: ");
        String q = scanner.nextLine();
        List<BooksData> results = library.search(q);
        results.forEach(System.out::println);
    }
    private static void issueFlow(LibraryOperations library) {
        int id = readInt("Enter book ID to issue: ");
        System.out.println(library.issueBook(id) ? "Issued." : "Not available.");
    }
    private static void returnFlow(LibraryOperations library) {
        int id = readInt("Enter book ID to return: ");
        System.out.println(library.returnBook(id) ? "Returned." : "Not issued.");
    }

    private static void removeFlow(LibraryOperations library) {
        int id = readInt("Enter book ID to remove: ");
        System.out.println(library.removeBook(id) ? "Removed." : "Not found.");
    }


}