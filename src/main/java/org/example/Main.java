package org.example;



import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryOperations ops = new LibraryOperations();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n========= 📚 Library Management =========");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Remove Book");
            System.out.println("6. List All Books");
            System.out.println("7. List All Members");
            System.out.println("8. List All Delete Member");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> ops.addBook();
                case 2 -> ops.addMember();
                case 3 -> ops.borrowBook();
                case 4 -> ops.returnBook();
                case 5 -> ops.removeBook();
                case 6 -> ops.listBooks();
                case 7 -> ops.listMembers();
                case 8 -> ops.deleteMember();
                case 0 -> {
                    System.out.println("👋 Exiting... Goodbye!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }

    /*
        --> Spring Boot is a framework that helps you quickly set up a Spring-based application.

        --> Spring Data JPA is a Spring module that provides an abstraction over JPA (Java Persistence API).

        --> JPA itself is just a specification (an interface) — it doesn’t have an implementation.

        --> Hibernate is the most commonly used JPA implementation, and Spring Boot uses it by default if you have spring-boot-starter-data-jpa in your dependencies.
     */
}
