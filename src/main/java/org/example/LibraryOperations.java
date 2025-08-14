package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class LibraryOperations {

    private final Scanner scanner = new Scanner(System.in);
    private final SessionFactory factory = new Configuration()
            .addAnnotatedClass(Book.class)
            .addAnnotatedClass(Member.class)
            .addAnnotatedClass(BorrowRecord.class)
            .configure()
            .buildSessionFactory();

    // ✅ Add a new Book
    public void addBook() {
        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();

            System.out.print("Enter book title: ");
            String title = scanner.nextLine();

            System.out.print("Enter author: ");
            String author = scanner.nextLine();

            System.out.print("Enter price: ");
            double price = scanner.nextDouble();
            scanner.nextLine();

            Book book = new Book(title, author, price);
            session.persist(book);

            tx.commit();
            System.out.println("✅ Book added successfully with ID: " + book.getId());
        }
    }

    // ✅ Add a new Member
    public void addMember() {
        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();

            System.out.print("Enter member name: ");
            String name = scanner.nextLine();

            System.out.print("Enter member email: ");
            String email = scanner.nextLine();

            Member member = new Member(name, email);
            session.persist(member);

            tx.commit();
            System.out.println("✅ Member added successfully with ID: " + member.getId());
        }
    }

    // ✅ Borrow a Book (find by ID + bySimpleNaturalId)
    public void borrowBook() {
        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();

            System.out.print("Enter book ID: ");
            Long bookId = scanner.nextLong();
            scanner.nextLine();

            Book book = session.find(Book.class, bookId);
            if (book == null) {
                System.out.println("❌ Book not found!");
                return;
            }

            System.out.print("Enter member email: ");
            String email = scanner.nextLine();

            Member member = session.bySimpleNaturalId(Member.class).load(email);
            if (member == null) {
                System.out.println("❌ Member not found!");
                return;
            }

            BorrowRecord record = new BorrowRecord(book, member, LocalDate.now());
            session.persist(record);

            tx.commit();
            System.out.println("✅ Book borrowed successfully!");
        }
    }

    // ✅ Return a Book (merge example)
    public void returnBook() {
        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();

            System.out.print("Enter borrow record ID: ");
            Long recordId = scanner.nextLong();
            scanner.nextLine();

            BorrowRecord record = session.find(BorrowRecord.class, recordId);
            if (record == null) {
                System.out.println("❌ Borrow record not found!");
                return;
            }

            record.setReturnDate(LocalDate.now());
            session.merge(record);

            tx.commit();
            System.out.println("✅ Book returned successfully!");
        }
    }

    // ✅ Remove a Book (remove example)
    public void removeBook() {
        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();

            System.out.print("Enter book ID: ");
            Long bookId = scanner.nextLong();
            scanner.nextLine();

            Book book = session.find(Book.class, bookId);
            if (book != null) {
                session.remove(book);
                tx.commit();
                System.out.println("✅ Book removed successfully!");
            } else {
                System.out.println("❌ Book not found!");
            }
        }
    }

    // ✅ View all Books
    public void listBooks() {
        try (Session session = factory.openSession()) {
            List<Book> books = session.createQuery("FROM Book", Book.class).list();
            if (books.isEmpty()) {
                System.out.println("📂 No book found.");
            } else {
                books.forEach(System.out::println);
            }
        }
    }

    public void listMembers(){
        try (Session session = factory.openSession()){
            List<Member> members = session.createQuery("FROM Member", Member.class).list();
            if (members.isEmpty()){
                System.out.println("No member found.");
            } else {
                members.forEach(System.out::println);
            }
        }
    }

    public void deleteMember() {
        System.out.print("Enter Member ID to delete: ");
        int memberId = Integer.parseInt(scanner.nextLine());

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Use Hibernate in-built find() to check
        Member member = session.find(Member.class, memberId);

        if (member == null) {
            System.out.println("❌ Member with ID " + memberId + " does not exist.");
        } else {
            session.remove(member); // in-built remove()
            System.out.println("✅ Member '" + member.getName() + "' deleted successfully.");
        }

        tx.commit();
        session.close();
    }

}
